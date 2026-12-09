<template>
  <section class="wrap seccion estrecha">
    <h1 class="titulo">Recuperar contraseña</h1>
    <p class="entrada">Escribe el correo de tu cuenta y te enviamos un enlace para crear una contraseña nueva.</p>

    <v-alert v-if="mensaje" type="success" variant="tonal" class="mb-4">{{ mensaje }}</v-alert>
    <v-form v-else @submit.prevent="enviar">
      <v-text-field id="correo" v-model.trim="correo" label="Correo" type="email" autocomplete="email" />
      <v-alert v-if="error" type="error" class="mb-4" variant="tonal">{{ error }}</v-alert>
      <v-btn type="submit" color="primary" size="large" :loading="cargando">Enviar enlace</v-btn>
    </v-form>

    <p class="enlaces"><router-link to="/acceso">Volver al acceso</router-link></p>
  </section>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { solicitarRecuperacion } from '@/data/api'

const correo = ref('')
const mensaje = ref('')
const error = ref('')
const cargando = ref(false)

async function enviar () {
  error.value = ''
  cargando.value = true
  try {
    mensaje.value = (await solicitarRecuperacion(correo.value)).mensaje
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'No se pudo enviar la solicitud.'
  } finally {
    cargando.value = false
  }
}
</script>

<style scoped>
.estrecha { max-width: 460px; }
.enlaces { margin-top: 20px; }
</style>
