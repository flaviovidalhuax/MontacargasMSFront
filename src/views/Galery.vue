<template>
  <section class="wrap seccion">
    <h1 class="titulo">Galería</h1>
    <p class="entrada">Equipos, detalles y partes del montacargas.</p>

    <v-chip-group v-model="categoria" mandatory selected-class="text-primary" class="mb-5">
      <v-chip v-for="c in categorias" :key="c" :value="c" filter class="mayus">{{ c }}</v-chip>
    </v-chip-group>

    <TransitionGroup name="foto" tag="div" class="mosaico">
      <button v-for="(f, i) in visibles" :key="f.src" type="button" class="item" @click="abierta = i">
        <img :src="f.src" :alt="f.titulo" loading="lazy">
        <span>{{ f.titulo }}</span>
      </button>
    </TransitionGroup>

    <v-dialog :model-value="actual !== undefined" max-width="1000" @update:model-value="abierta = null">
      <v-card v-if="actual">
        <img class="grande" :src="actual.src" :alt="actual.titulo">
        <v-card-actions>
          <v-btn icon="mdi-chevron-left" aria-label="Anterior" @click="mover(-1)" />
          <span class="pie">{{ actual.titulo }}</span>
          <v-btn icon="mdi-chevron-right" aria-label="Siguiente" @click="mover(1)" />
          <v-btn icon="mdi-close" aria-label="Cerrar" @click="abierta = null" />
        </v-card-actions>
      </v-card>
    </v-dialog>
  </section>
</template>

<script setup lang="ts">
import { computed, onMounted, onUnmounted, ref, watch } from 'vue'

// Para agregar fotos: copia el archivo en src/assets/galeria/<categoria>/
// El nombre del archivo se usa como título (los guiones se vuelven espacios).
const archivos = import.meta.glob<string>('@/assets/galeria/**/*.{jpg,jpeg,png,webp}', {
  eager: true,
  import: 'default',
})

const fotos = Object.entries(archivos).map(([ruta, src]) => {
  const partes = ruta.split('/')
  const nombre = partes.at(-1)!.replace(/\.\w+$/, '').replaceAll('-', ' ')
  return { src, categoria: partes.at(-2)!, titulo: nombre.charAt(0).toUpperCase() + nombre.slice(1) }
})

const categorias = ['todas', ...new Set(fotos.map(f => f.categoria))]
const categoria = ref('todas')
const visibles = computed(() => fotos.filter(f => categoria.value === 'todas' || f.categoria === categoria.value))

const abierta = ref<number | null>(null)
const actual = computed(() => (abierta.value === null ? undefined : visibles.value[abierta.value]))
watch(categoria, () => (abierta.value = null))

function mover (paso: number) {
  if (abierta.value === null) return
  const total = visibles.value.length
  abierta.value = (abierta.value + paso + total) % total
}

function teclas (e: KeyboardEvent) {
  if (e.key === 'ArrowLeft') mover(-1)
  if (e.key === 'ArrowRight') mover(1)
}

onMounted(() => window.addEventListener('keydown', teclas))
onUnmounted(() => window.removeEventListener('keydown', teclas))
</script>

<style scoped>
.mayus { text-transform: capitalize; }
.mosaico { display: grid; gap: 14px; grid-template-columns: repeat(auto-fill, minmax(min(100%, 260px), 1fr)); }
.item { position: relative; aspect-ratio: 4 / 3; overflow: hidden; border-radius: 14px; cursor: zoom-in; background: var(--ms-tinta); box-shadow: var(--ms-sombra); }
.item img { width: 100%; height: 100%; object-fit: cover; transition: transform .5s; }
.item span { position: absolute; inset: auto 0 0; padding: 28px 14px 10px; color: #fff; text-align: left; font-weight: 700; background: linear-gradient(transparent, rgba(0,0,0,.75)); }
.item:hover img, .item:focus-visible img { transform: scale(1.1); }
.foto-enter-active, .foto-leave-active { transition: opacity .35s, transform .35s; }
.foto-enter-from, .foto-leave-to { opacity: 0; transform: scale(.9); }
.grande { width: 100%; max-height: 75vh; object-fit: contain; background: #111; display: block; }
.pie { flex: 1; text-align: center; }
@media (prefers-reduced-motion: reduce) { .item img, .foto-enter-active, .foto-leave-active { transition: none; } }
</style>
