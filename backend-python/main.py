from fastapi import FastAPI, HTTPException
from pathlib import Path
import platform
import numpy as np
from keras.models import load_model
from tensorflow.keras.preprocessing import image
import easyocr
import re


app = FastAPI(title="Image Validator")

# -------------------------------
# 🔧 Configuración de rutas
# -------------------------------
if platform.system() == "Windows":
    BASE_DIR = Path(r"C:\Users\gfbat\Documents\maestria\TFM\Programa\encuesta\backend-python")
else:
    BASE_DIR = Path("/app")

IMAGES_DIR = BASE_DIR / "imagenes-guardadas"
MODEL_PATH = BASE_DIR / "modelo" / "modelo_mobilenetv2.h5"

# -------------------------------
# 🧠 Cargar modelo
# -------------------------------
if not MODEL_PATH.exists():
    raise FileNotFoundError(f"No se encontró el modelo en {MODEL_PATH}")

print(f"📦 Cargando modelo desde: {MODEL_PATH}")
model = load_model(MODEL_PATH)
IMG_SIZE = 224  # Tamaño usado durante el entrenamiento 

# -------------------------------
# 👁️ Inicializar EasyOCR (solo una vez)
# -------------------------------
print("🧠 Inicializando EasyOCR...")
reader = easyocr.Reader(['es', 'en'], gpu=False)  # español + inglés


# -------------------------------
# 🔍 Función para extraer número de documento
# -------------------------------

def extraer_numero_documento(image_path: Path) -> str:
    try:
        resultados = reader.readtext(str(image_path))
        #patron = r'\b[A-Z]?\d{9,10}[-.]?\d{1,4}\b'
        patron = r'\b\d{9,10}[-.]?\d{1}\b'
        
        for (_, texto, _) in resultados:
            # 🔹 Limpieza de texto OCR
            texto_limpio = (
                texto.replace("O", "0")
                     .replace("I", "1")
                     .replace("l", "1")
                     .replace(" ", "")
            )

            # 🔹 Buscar coincidencias
            coincidencias = re.findall(patron, texto_limpio)
            if coincidencias:
                numero = coincidencias[0]
                # 🧹 Quitar guiones o puntos del número
                numero_limpio = re.sub(r'[-.]', '', numero)
                return numero_limpio  # ✅ está dentro del if, no del for

        # 🔹 Si no se encontró ningún número
        return "9999999999"

    except Exception as e:
        print(f"⚠️ Error OCR: {e}")
        return "9999999999"

# -------------------------------
# 🔍 ENDPOINT DE VALIDACIÓN
# -------------------------------
@app.get("/check-image/{image_name}")
async def check_image(image_name: str):
    """
    Verifica si una imagen existe y la clasifica como 'Persona' o 'Documento'.
    Ejemplo: /check-image/foto1.jpg
    """
    image_path = IMAGES_DIR / image_name

    if not image_path.exists():
        raise HTTPException(status_code=404, detail=f"No se encontró la imagen {image_name}")

    try:
        # Cargar y preparar imagen
        img = image.load_img(image_path, target_size=(IMG_SIZE, IMG_SIZE))
        img_array = image.img_to_array(img) / 255.0
        img_array = np.expand_dims(img_array, axis=0)

        # Hacer predicción
        pred = model.predict(img_array)[0][0]

        # Interpretar resultado
        label = "Persona" if pred >= 0.5 else "Documento"
        confidence = float(pred if pred >= 0.5 else 1 - pred)
        documento_valido = bool(pred < 0.5)  # Documento válido si < 0.5

        
        # 🔹 Extraer número solo si es documento
        numero_documento = "9999999999"
        if documento_valido:
            numero_documento = extraer_numero_documento(image_path)

        return {
            "image": image_name,
            "label": label,
            "confidence": round(confidence, 4),
            "documento_valido": documento_valido,
            "numero_documento": numero_documento
        }

    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Error al procesar la imagen: {str(e)}")
