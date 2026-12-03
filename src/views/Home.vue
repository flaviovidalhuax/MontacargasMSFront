<template>
  <section class="wrap portada">
    <LogoMS width="min(520px, 100%)" :class="{ 'logo-slide': animate }" />
  </section>

  <section class="wrap seccion dos">
    <div>
      <h1 class="titulo">Servicio y venta de montacargas</h1>
      <p class="entrada">Mantenemos tu equipo trabajando y te ayudamos a elegir el siguiente.</p>
      <div class="acciones">
        <v-btn color="primary" size="large" to="/mantenimiento">Solicitar mantenimiento</v-btn>
        <v-btn variant="outlined" size="large" to="/venta">Ver equipos en venta</v-btn>
      </div>
    </div>
    <MontacargasPartes width="100%" class="partes" />
  </section>

  <section class="wrap seccion">
    <h2 class="subtitulo">Qué hacemos</h2>
    <div class="rejilla">
      <article v-for="s in servicios" :key="s.id" class="tarjeta">
        <v-icon :icon="s.icono" color="primary" size="36" />
        <h3>{{ s.titulo }}</h3>
        <p>{{ s.texto }}</p>
      </article>
    </div>
  </section>

  <section class="franja seccion">
    <div class="wrap">
      <h2 class="subtitulo">Marcas que atendemos</h2>
      <Marcas />
    </div>
  </section>
</template>

<script setup lang="ts">
import { onMounted, onUnmounted, ref } from 'vue'
// @ts-ignore componente SFC en JavaScript
import LogoMS from '@/components/LogoMS.vue'
// @ts-ignore componente SFC en JavaScript
import MontacargasPartes from '@/components/MontacargasPartes.vue'
import Marcas from '@/components/Marcas.vue'
import { servicios } from '@/data/catalogo'

const animate = ref(false)
let interval: number | undefined

function run () {
  animate.value = false
  requestAnimationFrame(() => requestAnimationFrame(() => (animate.value = true)))
}

onMounted(() => {
  run()
  interval = window.setInterval(run, 5000)
})
onUnmounted(() => window.clearInterval(interval))
</script>

<style scoped>
.portada { display: flex; justify-content: center; padding-top: 24px; overflow: hidden; }
.portada > * { background: #fff; border-radius: 16px; }
.logo-slide { animation: slideInFromLeft 2s ease-out forwards; }
@keyframes slideInFromLeft {
  from { transform: translateX(-100vw); opacity: 0; }
  to { transform: translateX(0); opacity: 1; }
}
.dos { display: grid; gap: 32px; align-items: center; grid-template-columns: repeat(auto-fit, minmax(min(100%, 380px), 1fr)); }
.partes { border-radius: 16px; }
</style>
