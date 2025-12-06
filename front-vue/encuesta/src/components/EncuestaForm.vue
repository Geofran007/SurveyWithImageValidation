<template>
  <div class="min-h-screen bg-gray-100 py-8">
    <div class="max-w-lg mx-auto bg-white shadow-xl rounded-2xl p-8">
      <h2 class="text-2xl font-bold text-center text-blue-700 mb-6">
        📝 Formulario de Encuesta
      </h2>

    <form @submit.prevent="enviarEncuesta" class="space-y-6">
      
      <!-- 🔹 Sección Datos del formulario -->
      <section>
        <h3 class="text-lg font-semibold text-gray-700 mb-3 border-b pb-1">Datos del formulario</h3>
        <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div>
            <label class="label">Fecha de Encuesta</label>
            <input v-model="form.fechaencuesta" type="date" class="input-field" readonly />
          </div>

          <div class="md:col-span-2">
            <label class="label">Observación</label>
            <textarea v-model="form.observacion" rows="3" class="input-field"></textarea>
          </div>

        </div>
      </section>

      <!-- 🔹 Sección Datos de la persona -->
      <section>
        <h3 class="text-lg font-semibold text-gray-700 mb-3 border-b pb-1">Datos de la persona</h3>
        <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
           <input 
                v-model="persona.nombre" 
                placeholder="Apellidos y Nombres" 
                class="input-field"
                maxlength="50"
                pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]{5,50}"
                title="Solo se permiten letras y espacios (máx. 50 caracteres)"
                @input="persona.nombre = persona.nombre.toUpperCase()"
          />
          <label class="label">Género</label>
          <select v-model="persona.genero" class="input-field">
            <option disabled value="">Seleccione...</option>
            <option value="M">Masculino</option>
            <option value="F">Femenino</option>
          </select>
          <input 
                v-model="persona.edad" 
                type="number" 
                placeholder="Edad" 
                class="input-field"
                min="0"
                max="125"
                oninput="if(this.value.length > 3) this.value = this.value.slice(0, 3)"
              />
              <input 
                v-model="persona.identificacion" 
                placeholder="Identificación" 
                class="input-field"
                inputmode="numeric"
                pattern="[0-9]{10}"
                maxlength="10"
                minlength="10"
                required
                oninput="this.value = this.value.replace(/[^0-9]/g, '').slice(0,10)"
                title="Debe contener exactamente 10 dígitos numéricos"
              />
          <input 
                v-model="persona.direccion" 
                placeholder="Dirección" 
                class="input-field md:col-span-2"
                pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]{5,50}"
                minlength="5"
                maxlength="50"
                required
                title="La dirección debe tener entre 5 y 50 caracteres (solo letras, números y espacios)"
                @input="persona.direccion = persona.direccion.toUpperCase()"
              />
          <input 
                v-model="persona.telefono" 
                placeholder="Teléfono" 
                class="input-field"
                inputmode="numeric"
                pattern="09[0-9]{8}"
                maxlength="10"
                minlength="10"
                required
                oninput="this.value = this.value.replace(/[^0-9]/g, '').slice(0,10)"
                title="El teléfono debe comenzar con 09 y tener exactamente 10 dígitos numéricos"
              />
          <select 
                v-model="persona.idtipodocumento" 
                class="input-field"
                required
              >
                <option disabled value="">Seleccione tipo de documento</option>
                <option value="1">Documento de identidad</option>
                <option value="2">Pasaporte</option>
                <option value="3">Licencia de conducir</option>
                <option value="4">Otro</option>
          </select>
         </div>
      </section>

      <!-- 🔹 Imagen -->
      <section>
        <h3 class="text-lg font-semibold text-gray-700 mb-3 border-b pb-1">Imagen del documento</h3>
        <input type="file" @change="onFileChange" class="w-full text-sm text-gray-600 file:mr-4 file:py-2 file:px-4 
              file:rounded-full file:border-0 file:text-sm file:font-semibold
              file:bg-blue-50 file:text-blue-700 hover:file:bg-blue-100" />
      </section>

      <!-- 🔹 Botón -->
      <div class="pt-4 flex justify-center">
        <button type="submit"
          class="bg-blue-600 hover:bg-blue-700 text-white font-semibold px-6 py-2 rounded-full shadow-md transition duration-300 ease-in-out">
          Enviar Encuesta
        </button>
      </div>
      <div v-if="cargando" class="text-center text-blue-600 font-semibold mt-4">
        ⏳ Cargando... Por favor espere.
      </div>
    </form>

    </div>
  </div>
</template>


<script setup>
import axios from 'axios'
import { ref } from 'vue'

// Datos iniciales
const form = ref({
  fechaencuesta: '',
  observacion: '',
  iddestadoformulario: 1,
})

const persona = ref({
  nombre: '',
  genero: '',
  edad: '',
  identificacion: '',
  direccion: '',
  telefono: '',
  idtipodocumento: 1,
})

const cargando = ref(false)

const imagen = ref(null)

// Obtener fecha actual en formato yyyy-mm-dd
const hoy = new Date().toISOString().split('T')[0]
form.value.fechaencuesta = hoy

// Capturar archivo
function onFileChange(event) {
  imagen.value = event.target.files[0]
}

// Enviar al backend
async function enviarEncuesta() {
  try {
    // 1️⃣ Crear el formulario (solo datos JSON)
    const data = {
      fechaencuesta: form.value.fechaencuesta,
      observacion: form.value.observacion,
      iddestadoformulario: form.value.iddestadoformulario,
      imagen:"",
      personaCollection: [persona.value],
    }

    const resFormulario = await axios.post('http://localhost:8080/formulario/post', data)
    const nuevoId = resFormulario.data.id // el backend devuelve el formulario guardado con su ID

    console.log('🟢 Formulario creado con ID:', nuevoId)

    // 2️⃣ Subir imagen si existe
    if (imagen.value) {
      const formData = new FormData()
      formData.append('file', imagen.value)

      const resImagen = await axios.post(`http://localhost:8080/imagen/${nuevoId}/imagen`, formData, {
        headers: { 'Content-Type': 'multipart/form-data' },
      })

      console.log('📸 Imagen subida:', resImagen.data)

// 3️⃣ Verificar resultado del backend (validación)
const resultado = resImagen.data.resultado
const validacion = resImagen.data.validacion

        if (validacion && resultado && typeof resultado === 'object' && resultado.documento_valido === true) {
          alert(`✅ Imagen válida (${resultado.label}) con confianza ${(resultado.confidence * 100).toFixed(2)}%`)
        } else if (validacion && resultado && typeof resultado === 'object' && resultado.documento_valido === false) {
          alert(`❌ Imagen inválida (${resultado.label}) con confianza ${(resultado.confidence * 100).toFixed(2)}%`)
        } else if (typeof resultado === 'string') {
          alert(`⚠️ ${resultado}`) // muestra “Error en validación” si vino texto
        } else {
          alert('⚠️ Imagen subida, pero no se recibió resultado de validación.')
        }

    }else {
      alert('⚠️ Formulario enviado sin imagen.')
    }

    
    
  } catch (error) {
    console.error('❌ Error al enviar encuesta:', error)
    alert('Error al enviar la encuesta')
  }
}
</script>


<style scoped>
.input-field {
  @apply w-full border border-gray-300 rounded-lg px-3 py-2 text-sm focus:ring-2 focus:ring-blue-400 focus:outline-none;
}
</style>
