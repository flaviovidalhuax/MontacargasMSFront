<template>
  <div class="firma-pad">
    <p class="etiqueta">{{ etiqueta }}</p>
    <canvas ref="lienzo" class="firma" width="600" height="200" :aria-label="`Recuadro para firmar: ${etiqueta}`"
      @pointerdown="empezar" @pointermove="trazar" @pointerup="terminar" @pointercancel="terminar" />
    <v-btn size="small" variant="text" @click="borrar">Borrar firma</v-btn>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref, watch } from 'vue'

const props = defineProps<{ modelValue: string, etiqueta: string }>()
const emit = defineEmits<{ 'update:modelValue': [valor: string] }>()

const lienzo = ref<HTMLCanvasElement>()
let dibujando = false
let hayTrazo = false

function ctx () { return lienzo.value!.getContext('2d')! }

function preparar () {
  const c = ctx()
  c.lineWidth = 3
  c.lineCap = 'round'
  c.lineJoin = 'round'
  c.strokeStyle = '#000'
}

function punto (e: PointerEvent) {
  const r = lienzo.value!.getBoundingClientRect()
  return { x: (e.clientX - r.left) * (lienzo.value!.width / r.width), y: (e.clientY - r.top) * (lienzo.value!.height / r.height) }
}

function empezar (e: PointerEvent) {
  dibujando = true
  lienzo.value!.setPointerCapture(e.pointerId)
  const p = punto(e)
  ctx().beginPath()
  ctx().moveTo(p.x, p.y)
}

function trazar (e: PointerEvent) {
  if (!dibujando) return
  const p = punto(e)
  ctx().lineTo(p.x, p.y)
  ctx().stroke()
  hayTrazo = true
}

function terminar () {
  if (!dibujando) return
  dibujando = false
  if (hayTrazo) emit('update:modelValue', lienzo.value!.toDataURL('image/png'))
}

function limpiarLienzo () {
  if (!lienzo.value) return
  ctx().clearRect(0, 0, lienzo.value.width, lienzo.value.height)
  hayTrazo = false
}

function borrar () {
  limpiarLienzo()
  emit('update:modelValue', '')
}

// Si el formulario se reinicia desde fuera, se limpia el recuadro
watch(() => props.modelValue, v => { if (v === '') limpiarLienzo() })
onMounted(preparar)
</script>

<style scoped>
.etiqueta { margin: 8px 0 4px; font-weight: 600; }
.firma { width: 100%; max-width: 600px; aspect-ratio: 3 / 1; background: #fff; border: 2px dashed #888; border-radius: 8px; touch-action: none; cursor: crosshair; display: block; }
</style>
