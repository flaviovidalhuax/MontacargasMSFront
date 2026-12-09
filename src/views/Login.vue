<template>
  <section class="wrap seccion estrecha">
    <h1 class="titulo">Acceso</h1>
    <p class="entrada">Ingresa para llenar órdenes de servicio.</p>

    <v-form @submit.prevent="enviar">
      <v-text-field id="usuario" v-model.trim="usuario" label="Usuario" autocomplete="username" />
      <v-text-field id="clave" v-model="clave" label="Contraseña" type="password" autocomplete="current-password" />
      <v-alert v-if="error" type="error" class="mb-4" variant="tonal">{{ error }}</v-alert>
      <v-btn type="submit" color="primary" size="large" :loading="cargando">Entrar</v-btn>
    </v-form>

    <p class="enlaces">
      <router-link to="/recuperar">¿Olvidaste tu contraseña?</router-link>
      <router-link to="/registro">Crear cuenta</router-link>
    </p>
  </section>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { iniciarSesion } from '@/data/api'

const router = useRouter()
const route = useRoute()
const usuario = ref('')
const clave = ref('')
const error = ref('')
const cargando = ref(false)

async function enviar () {
  error.value = ''
  cargando.value = true
  try {
    await iniciarSesion(usuario.value, clave.value)
    router.replace(typeof route.query.destino === 'string' ? route.query.destino : '/orden')
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'No se pudo iniciar sesión.'
  } finally {
    cargando.value = false
  }
}
</script>

<style scoped>
.estrecha { max-width: 460px; }
.enlaces { margin-top: 20px; display: flex; flex-wrap: wrap; gap: 8px 24px; }
</style>
