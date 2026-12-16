<template>
  <section class="wrap seccion estrecha">
    <h1 class="titulo">Contacto y cotización</h1>
    <p class="entrada">Completa los datos y envía tu solicitud por WhatsApp.</p>

    <v-form @submit.prevent="enviar">
      <v-text-field v-model.trim="form.nombre" label="Nombre o empresa" :rules="[requerido]" />
      <v-text-field v-model.trim="form.interes" label="¿Qué necesitas?" :rules="[requerido]" />
      <v-text-field v-model.trim="form.equipo" label="Marca y modelo del equipo (opcional)" />
      <v-textarea v-model.trim="form.mensaje" label="Detalles" />
      <v-btn type="submit" color="primary" size="large" prepend-icon="mdi-whatsapp">Enviar por WhatsApp</v-btn>
    </v-form>

    <ul class="datos">
      <li v-if="empresa.telefono"><v-icon icon="mdi-phone" /> <a :href="`tel:${empresa.telefono}`">{{ empresa.telefono }}</a></li>
      <li v-if="empresa.correo"><v-icon icon="mdi-email" /> <a :href="`mailto:${empresa.correo}`">{{ empresa.correo }}</a></li>
      <li v-if="empresa.direccion"><v-icon icon="mdi-map-marker" /> {{ empresa.direccion }}</li>
    </ul>
  </section>
</template>

<script setup lang="ts">
import { reactive, watch } from 'vue'
import { useRoute } from 'vue-router'
import { empresa, enlaceWhatsApp } from '@/data/empresa'

const route = useRoute()
const form = reactive({ nombre: '', interes: '', equipo: '', mensaje: '' })
watch(() => route.query.interes, v => { if (typeof v === 'string') form.interes = v }, { immediate: true })

const requerido = (v: string) => !!v || 'Campo obligatorio'

function enviar () {
  if (!form.nombre || !form.interes) return
  const texto = [
    `Hola, soy ${form.nombre}.`,
    `Necesito: ${form.interes}`,
    form.equipo && `Equipo: ${form.equipo}`,
    form.mensaje,
  ].filter(Boolean).join('\n')
  window.open(enlaceWhatsApp(texto), '_blank', 'noopener')
}
</script>

<style scoped>
.estrecha { max-width: 720px; }
.datos { list-style: none; padding: 0; margin-top: 32px; display: grid; gap: 10px; }
.datos li { display: flex; gap: 12px; align-items: center; padding: 12px 14px; border: 1px solid var(--ms-borde); border-radius: 12px; background: var(--ms-fondo-suave); overflow-wrap: anywhere; }
.datos a { color: var(--ms-enlace); font-weight: 600; text-decoration: none; }
.datos a:hover { text-decoration: underline; }
</style>
