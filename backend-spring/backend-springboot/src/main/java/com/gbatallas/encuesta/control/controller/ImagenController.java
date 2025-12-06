package com.gbatallas.encuesta.control.controller;

import com.gbatallas.encuesta.control.model.Formulario;
import com.gbatallas.encuesta.control.service.FormularioService;
import com.gbatallas.encuesta.control.service.PersonaService;
import java.io.File;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

/**
 * Controlador para subir y validar imágenes Flujo: 1️⃣ Se guarda la imagen en
 * la carpeta configurada 2️⃣ Se actualiza el formulario con el nombre de la
 * imagen 3️⃣ Se llama al microservicio de validación (FastAPI)
 */
@RestController
@RequestMapping("/imagen")
public class ImagenController {

    @Autowired
    private FormularioService formularioService;

    @Autowired
    private PersonaService personaService;

    @Value("${app.upload.dir:/app/imagenes-guardadas}")
    private String uploadDir;

    // URL base del microservicio Python (en Docker usa el nombre del servicio)
    private static final String VALIDACION_URL_BASE = "http://microservicio-validar:8000/check-image/";

    @PostMapping("/{id}/imagen")
    public ResponseEntity<?> subirImagen(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        try {
            // 🔍 Buscar formulario por ID
            Formulario formulario = formularioService.findById(id);
            if (formulario == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Formulario no encontrado"));
            }

            // 🧹 Eliminar imagen anterior si existía
            if (formulario.getImagen() != null && !formulario.getImagen().isBlank()) {
                String oldRuta = uploadDir + File.separator + formulario.getImagen();
                File oldImagen = new File(oldRuta);
                if (oldImagen.exists()) {
                    oldImagen.delete();
                }
            }

            // 📦 Obtener extensión y guardar nueva imagen
            String originalName = file.getOriginalFilename();
            String extension = "";
            if (originalName != null && originalName.contains(".")) {
                extension = originalName.substring(originalName.lastIndexOf("."));
            }

            String nombreImagen = id + extension;
            String ruta = uploadDir + File.separator + nombreImagen;
            File newImagen = new File(ruta);
            file.transferTo(newImagen);

            // 🧾 Actualizar el formulario con el nombre de la nueva imagen
            formulario.setImagen(nombreImagen);
            formularioService.save(formulario);

            // -------------------------------------------------------------
            // 🧠 Llamar al microservicio de validación (Python - FastAPI)
            // -------------------------------------------------------------
            String validarUrl = VALIDACION_URL_BASE + nombreImagen;
            String validacion = "";
            RestTemplate restTemplate = new RestTemplate();

            Map<String, Object> resultado = null;
            int intentos = 0;
            Boolean exito = false;

            while (intentos < 3 && !exito) {
                try {
                    ResponseEntity<Map> response = restTemplate.getForEntity(validarUrl, Map.class);

                    if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                        resultado = response.getBody();
                        exito = true;
                        System.out.println("✅ Validación recibida: " + resultado);
                    } else {
                        System.out.println("⏳ Intento " + (intentos + 1) + ": sin respuesta válida, reintentando...");
                        Thread.sleep(1000);
                    }
                } catch (Exception ex) {
                    System.err.println("⚠️ Error al llamar a microservicio (intento " + (intentos + 1) + "): " + ex.getMessage());
                    Thread.sleep(1000);
                }
                intentos++;
            }
            // Si no hubo éxito tras varios intentos
            if (!exito) {
                System.err.println("❌ No se pudo obtener resultado de validación tras varios intentos");
                resultado = Map.of(
                        "label", "Sin resultado",
                        "confidence", 0.0,
                        "documento_valido", false
                );
            }

            // Guardar observación del resultado
            if (resultado != null) {
                formulario.setObservacion("Validación automática: " + resultado.get("label")
                        + " (confianza " + resultado.get("confidence") + ")");
                formularioService.save(formulario);
            }

            // Evaluar validación con persona
            String numeroDocumento = (String) resultado.get("numero_documento");
            boolean personaEnFormulario = personaService.existeEnFormulario(numeroDocumento, id);

            if (personaEnFormulario && Boolean.TRUE.equals(resultado.get("documento_valido"))) {
                validacion = "Correcto";
            } else if (!personaEnFormulario && Boolean.TRUE.equals(resultado.get("documento_valido"))) {
                validacion = "Novedad en número";
            } else {
                validacion = "Novedad en documento";
            }

            // 🟢 🔚 Finalmente devuelves la respuesta al frontend
            return ResponseEntity.ok(Map.of(
                    "mensaje", "Imagen reemplazada y validada con éxito",
                    "archivo", nombreImagen,
                    "resultado", resultado,
                    "validacion", validacion
            ));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
