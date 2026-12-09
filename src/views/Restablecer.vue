<template>
  <section class="wrap seccion estrecha">
    <h1 class="titulo">Contraseña nueva</h1>

    <v-alert v-if="!token" type="error" variant="tonal" class="mb-4">
      El enlace está incompleto. <router-link to="/recuperar">Pide uno nuevo.</router-link>
    </v-alert>
    <v-alert v-else-if="listo" type="success" variant="tonal" class="mb-4">
      Contraseña actualizada. <router-link to="/acceso">Entrar</router-link>
    </v-alert>
    <v-form v-else @submit.prevent="enviar">
      <v-text-field id="clave" v-model="clave" label="Contraseña nueva" type="password" autocomplete="new-password" hint="Mínimo 10 caracteres" />
      <v-text-field id="clave2" v-model="clave2" label="Repite la contraseña" type="password" autocomplete="new-password" />
      <v-alert v-if="error" type="error" class="mb-4" variant="tonal">{{ error }}</v-alert>
      <v-btn type="submit" color="primary" size="large" :loading="cargando">Guardar contraseña</v-btn>
    </v-form>
  </section>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { useRoute } from 'vue-router'
import { restablecerClave } from '@/data/api'

const route = useRoute()
const token = computed(() => (typeof route.query.token === 'string' ? route.query.token : ''))
const clave = ref('')
const clave2 = ref('')
const error = ref('')
const cargando = ref(false)
const listo = ref(false)

async function enviar () {
  error.value = ''
  if (clave.value.length < 10) { error.value = 'La contraseña debe tener al menos 10 caracteres.'; return }
  if (clave.value !== clave2.value) { error.value = 'Las contraseñas no coinciden.'; return }
  cargando.value = true
  try {
    await restablecerClave(token.value, clave.value)
    listo.value = true
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'No se pudo cambiar la contraseña.'
  } finally {
    cargando.value = false
  }
}
</script>

<style scoped>
.estrecha { max-width: 460px; }
</style>
