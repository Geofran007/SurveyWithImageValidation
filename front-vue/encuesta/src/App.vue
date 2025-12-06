<template>
  <div class="min-h-screen bg-gray-100">
    <header class="bg-blue-700 text-white p-4 text-center text-2xl font-bold">
      Encuesta Ciudadana
    </header>

    <!-- Aquí se muestra el formulario -->
    <main class="mt-6">
      <EncuestaForm />
    </main>
  </div>
</template>

<script setup>
import EncuestaForm from './components/EncuestaForm.vue'
</script>

<style>
body {
  margin: 0;
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}
</style>
