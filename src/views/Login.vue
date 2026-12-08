<template>
  <section class="wrap seccion estrecha">
    <h1 class="titulo">Acceso</h1>
    <p class="entrada">Ingresa para llenar órdenes de servicio.</p>

    <v-alert v-if="!configurado" type="warning" class="mb-4" variant="tonal">
      Falta configurar usuario y clave. Copia <code>.env.example</code> a <code>.env</code> y llena
      <code>VITE_USUARIO</code> y <code>VITE_CLAVE</code>.
    </v-alert>

    <v-form @submit.prevent="enviar">
      <v-text-field id="usuario" v-model.trim="usuario" label="Usuario" autocomplete="username" />
      <v-text-field id="clave" v-model="clave" label="Contraseña" type="password" autocomplete="current-password" />
      <v-alert v-if="error" type="error" class="mb-4" variant="tonal">Usuario o contraseña incorrectos.</v-alert>
      <v-btn type="submit" color="primary" size="large">Entrar</v-btn>
    </v-form>
  </section>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { configurado, entrar } from '@/data/auth'

const router = useRouter()
const route = useRoute()
const usuario = ref('')
const clave = ref('')
const error = ref(false)

function enviar () {
  error.value = !entrar(usuario.value, clave.value)
  if (!error.value) router.replace(typeof route.query.destino === 'string' ? route.query.destino : '/orden')
}
</script>

<style scoped>
.estrecha { max-width: 460px; }
</style>
