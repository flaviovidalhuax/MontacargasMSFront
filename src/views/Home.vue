<template>
  <section class="logo-inicio">
    <LogoMS width="min(520px, 100%)" :class="{ 'logo-slide': animate }" />
  </section>

  <section class="portada">
    <img class="fondo" :src="fondo" alt="Montacargas de contrapeso" fetchpriority="high">
    <div class="wrap contenido">
      <div class="texto">
        <h1 class="titulo">Servicio y venta de montacargas</h1>
        <p class="entrada">Mantenemos tu equipo trabajando y te ayudamos a elegir el siguiente.</p>
        <div class="acciones">
          <v-btn color="secondary" size="large" to="/mantenimiento">Solicitar mantenimiento</v-btn>
          <v-btn variant="outlined" size="large" to="/venta">Ver equipos en venta</v-btn>
        </div>
      </div>
    </div>
  </section>

  <section class="wrap seccion centrada">
    <h2 class="subtitulo">Conoce tu montacargas</h2>
    <p class="entrada">Revisamos cada parte: mástil, horquillas, ejes, contrapeso y cabina.</p>
    <MontacargasPartes width="min(760px, 100%)" class="partes" />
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
import fondo from '@/assets/galeria/equipos/montacargas-vista-completa.jpg'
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
.portada { position: relative; isolation: isolate; display: flex; align-items: center; min-height: min(620px, 80vh); background: var(--ms-tinta); color: #fff; }
.fondo { position: absolute; top: 0; right: 0; width: 65%; height: 100%; object-fit: cover; object-position: center 70%; z-index: -2; }
.portada::after { content: ''; position: absolute; inset: 0; z-index: -1; background: linear-gradient(90deg, var(--ms-tinta) 35%, rgba(13,27,46,0) 60%); }
.contenido { padding-block: 48px; }
.texto { max-width: 480px; }
.texto .entrada { opacity: 1; }
.logo-inicio { display: flex; justify-content: center; overflow: hidden; background: #fff; padding: 8px 16px; }
.logo-slide { animation: entraIzquierda 2s ease-out forwards; }
@keyframes entraIzquierda {
  from { transform: translateX(-100vw); opacity: 0; }
  to { transform: translateX(0); opacity: 1; }
}
@media (prefers-reduced-motion: reduce) { .logo-slide { animation: none; } }
.centrada { display: flex; flex-direction: column; align-items: center; text-align: center; }
.partes { border-radius: 16px; }
@media (max-width: 800px) {
  .portada { flex-direction: column; min-height: 0; }
  .portada::after { display: none; }
  .fondo { position: static; width: 100%; height: auto; aspect-ratio: 3 / 2; z-index: 0; }
  .contenido { padding-block: 32px; }
}
</style>
