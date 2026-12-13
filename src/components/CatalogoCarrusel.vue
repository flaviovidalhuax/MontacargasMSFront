<template>
  <div class="carrusel">
    <v-btn v-if="desborda" class="flecha izq" icon="mdi-chevron-left" variant="text" aria-label="Anterior" @click="mover(-1)" />
    <div ref="pista" class="pista" tabindex="0" role="region" aria-label="Catálogo de montacargas" @keydown.left.prevent="mover(-1)" @keydown.right.prevent="mover(1)">
      <CardEquipo v-for="c in cards" :key="c.id" :card="c" class="item" />
    </div>
    <v-btn v-if="desborda" class="flecha der" icon="mdi-chevron-right" variant="text" aria-label="Siguiente" @click="mover(1)" />
  </div>
</template>

<script setup lang="ts">
import { nextTick, onBeforeUnmount, onMounted, ref, watch } from 'vue'
import CardEquipo from '@/components/CardEquipo.vue'
import type { CardEquipo as Card } from '@/data/api'

const props = defineProps<{ cards: Card[] }>()

const pista = ref<HTMLElement>()
const desborda = ref(false)
let observador: ResizeObserver | undefined

function medir () {
  const p = pista.value
  desborda.value = !!p && p.scrollWidth > p.clientWidth + 4
}

function mover (sentido: number) {
  const p = pista.value
  if (!p) return
  const quieto = window.matchMedia('(prefers-reduced-motion: reduce)').matches
  p.scrollBy({ left: sentido * p.clientWidth * 0.9, behavior: quieto ? 'auto' : 'smooth' })
}

onMounted(() => {
  medir()
  if (pista.value && 'ResizeObserver' in window) {
    observador = new ResizeObserver(medir)
    observador.observe(pista.value)
  }
})
onBeforeUnmount(() => observador?.disconnect())
watch(() => props.cards.length, () => nextTick(medir))
</script>

<style scoped>
.carrusel { position: relative; display: flex; align-items: center; gap: 4px; }
.pista { flex: 1; min-width: 0; display: grid; grid-auto-flow: column; grid-auto-columns: min(88%, 400px); gap: 20px;
  overflow-x: auto; scroll-snap-type: x mandatory; padding: 4px 2px 12px; }
.item { scroll-snap-align: start; }
.flecha { flex: none; }
.pista:focus-visible { outline: 2px solid var(--ms-azul); outline-offset: 2px; border-radius: 8px; }
@media (max-width: 600px) { .flecha { display: none; } }
</style>
