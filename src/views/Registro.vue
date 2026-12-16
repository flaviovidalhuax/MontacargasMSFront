<template>
  <section class="wrap seccion estrecha">
    <h1 class="titulo">Crear cuenta</h1>
    <p class="entrada">Crea tu cuenta para registrar órdenes de servicio. Si eres administrador, escribe también tu código.</p>

    <v-form @submit.prevent="enviar">
      <v-text-field id="usuario" v-model.trim="f.usuario" label="Usuario" autocomplete="username" hint="Letras, números, punto, guion y guion bajo" />
      <v-text-field id="correo" v-model.trim="f.correo" label="Correo" type="email" autocomplete="email" hint="Se usa para recuperar tu contraseña" />
      <v-text-field id="clave" v-model="f.clave" label="Contraseña" type="password" autocomplete="new-password" hint="Mínimo 10 caracteres" />
      <v-text-field id="clave2" v-model="clave2" label="Repite la contraseña" type="password" autocomplete="new-password" />
      <v-text-field id="codigo" v-model.trim="f.codigo" label="Código de administrador (opcional)" autocomplete="off"
        hint="Déjalo vacío si eres usuario normal" persistent-hint class="mb-4" />
      <v-alert v-if="error" type="error" class="mb-4" variant="tonal">{{ error }}</v-alert>
      <v-btn type="submit" color="primary" size="large" :loading="cargando">Crear cuenta</v-btn>
    </v-form>

    <p class="enlaces"><router-link to="/acceso">Ya tengo cuenta</router-link></p>
  </section>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { registrarUsuario } from '@/data/api'

const router = useRouter()
const f = reactive({ usuario: '', correo: '', clave: '', codigo: '' })
const clave2 = ref('')
const error = ref('')
const cargando = ref(false)

async function enviar () {
  error.value = ''
  if (f.clave.length < 10) { error.value = 'La contraseña debe tener al menos 10 caracteres.'; return }
  if (f.clave !== clave2.value) { error.value = 'Las contraseñas no coinciden.'; return }
  cargando.value = true
  try {
    await registrarUsuario({ ...f })
    router.replace('/orden')
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'No se pudo crear la cuenta.'
  } finally {
    cargando.value = false
  }
}
</script>

<style scoped>
.estrecha { max-width: 460px; }
.enlaces { margin-top: 20px; }
</style>
