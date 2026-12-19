<script setup>
// Montacargas que se desarma pieza por pieza y se vuelve a armar.
// Las piezas están en src/assets/desarme/ (WebP con transparencia, recortadas de la foto del montacargas).
const imagenes = Object.fromEntries(
  Object.entries(import.meta.glob('@/assets/desarme/*.webp', { eager: true, import: 'default' }))
    .map(([ruta, src]) => [ruta.split('/').pop().replace('.webp', ''), src]),
)

defineProps({
  // Ancho (cualquier unidad CSS). El alto se ajusta solo (cuadrado).
  width: { type: String, default: '100%' },
  // Duración del ciclo completo
  duration: { type: String, default: '12s' },
  // 'infinite' para repetir, o '1' para que se reproduzca una sola vez
  iterations: { type: String, default: 'infinite' },
  // Muestra el nombre de cada pieza mientras está separada
  etiquetas: { type: Boolean, default: true },
  // Usa el fondo naranja de la foto. Con false queda transparente.
  fondo: { type: Boolean, default: true },
})
</script>

<template>
  <div
    class="desarme"
    role="img"
    aria-label="Montacargas que se desarma en sus partes principales: mástil, rejilla de apoyo de carga, carro portahorquillas, horquillas, cabina, asiento, volante, contrapeso, chasis, eje de dirección y eje de tracción"
    :style="{ width, '--dur': duration, '--iter': iterations, background: fondo ? undefined : 'transparent' }"
  >
    <img v-if="fondo" class="fondo" :src="imagenes['fondo']" alt="" />
    <span class="sombra" />
    <figure class="pieza" :style="{ left: '54.259%', top: '38.241%', width: '13.796%', '--dx': 8, '--dy': -22, '--rot': '2deg', '--i': 0 }">
      <img :src="imagenes['mastil']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Mástil</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '60.926%', top: '52.963%', width: '11.111%', '--dx': 16, '--dy': 4, '--rot': '4deg', '--i': 1 }">
      <img :src="imagenes['rejilla']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Rejilla de apoyo de carga</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '60.926%', top: '61.111%', width: '10.926%', '--dx': 14, '--dy': 9, '--rot': '-3deg', '--i': 2 }">
      <img :src="imagenes['carro']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Carro portahorquillas</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '58.426%', top: '63.519%', width: '33.519%', '--dx': 3, '--dy': 16, '--rot': '2deg', '--i': 3 }">
      <img :src="imagenes['horquillas']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Horquillas</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '31.019%', top: '40.093%', width: '25.833%', '--dx': -14, '--dy': -30, '--rot': '-3deg', '--i': 4 }">
      <img :src="imagenes['cabina']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Cabina</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '39.074%', top: '50.463%', width: '11.296%', '--dx': -4, '--dy': -16, '--rot': '-4deg', '--i': 5 }">
      <img :src="imagenes['asiento']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Asiento</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '51.759%', top: '52.593%', width: '5.278%', '--dx': 4, '--dy': -24, '--rot': '6deg', '--i': 6 }">
      <img :src="imagenes['volante']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Volante</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '24.352%', top: '48.796%', width: '18.056%', '--dx': -14, '--dy': 4, '--rot': '-2deg', '--i': 7 }">
      <img :src="imagenes['contrapeso']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Contrapeso</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '24.815%', top: '66.759%', width: '9.074%', '--dx': -12, '--dy': 16, '--rot': '-8deg', '--i': 8 }">
      <img :src="imagenes['rueda-tras']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Eje de dirección</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '30.741%', top: '49.63%', width: '24.815%', '--dx': 0, '--dy': 2, '--rot': '0deg', '--i': 9 }">
      <img :src="imagenes['chasis']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Chasis</figcaption>
    </figure>
    <figure class="pieza" :style="{ left: '46.111%', top: '63.981%', width: '12.315%', '--dx': 0, '--dy': 17, '--rot': '6deg', '--i': 10 }">
      <img :src="imagenes['rueda-del']" alt="" draggable="false" />
      <figcaption v-if="etiquetas" class="etiqueta">Eje de tracción</figcaption>
    </figure>
  </div>
</template>

<style scoped>
.desarme { position: relative; aspect-ratio: 1 / 1; max-width: 100%; overflow: hidden; container-type: inline-size; border-radius: 16px; background: #ff5a0a; --dur: 12s; }
.fondo { position: absolute; inset: 0; width: 100%; height: 100%; object-fit: cover; }
.sombra { position: absolute; left: 25%; top: 74%; width: 62%; height: 7%; border-radius: 50%; background: radial-gradient(closest-side, rgba(70, 15, 0, .55), transparent); filter: blur(4px);
  animation: sombra var(--dur) ease-in-out var(--iter, infinite) both; }
.pieza { position: absolute; margin: 0; will-change: transform; transform-origin: 50% 50%;
  animation: desarmar var(--dur) cubic-bezier(.65, 0, .35, 1) var(--iter, infinite) both; animation-delay: calc(var(--i) * 0.08s); }
.pieza img { display: block; width: 100%; height: auto; user-select: none; -webkit-user-drag: none; filter: drop-shadow(0 .5cqw .8cqw rgba(40, 10, 0, .3)); }
.etiqueta { position: absolute; left: 50%; top: 50%; white-space: nowrap; pointer-events: none; opacity: 0;
  padding: .25em .7em; border-radius: 999px; background: rgba(13, 27, 46, .82); color: #fff; font: 600 max(10px, 1.9cqw) / 1.2 var(--ms-fuente, system-ui, sans-serif);
  transform: translate(-50%, -50%); animation: etiqueta var(--dur) ease-in-out var(--iter, infinite) both; animation-delay: calc(var(--i) * 0.08s); }

/* Armado 0-8 %, se separa hasta 36 %, se muestra desarmado hasta 64 %, vuelve hasta 92 % */
@keyframes desarmar {
  0%, 8% { transform: translate(0, 0) rotate(0deg); }
  36%, 64% { transform: translate(calc(var(--dx) * 1cqw), calc(var(--dy) * 1cqw)) rotate(var(--rot)); }
  92%, 100% { transform: translate(0, 0) rotate(0deg); }
}
@keyframes etiqueta {
  0%, 30% { opacity: 0; transform: translate(-50%, -50%) rotate(0deg); }
  40%, 60% { opacity: 1; transform: translate(-50%, -50%) rotate(calc(var(--rot) * -1)); }
  70%, 100% { opacity: 0; transform: translate(-50%, -50%) rotate(0deg); }
}
@keyframes sombra {
  0%, 8% { opacity: 1; transform: scaleX(1); }
  36%, 64% { opacity: .3; transform: scaleX(.7); }
  92%, 100% { opacity: 1; transform: scaleX(1); }
}
/* Sin movimiento: se queda el montacargas armado y sin etiquetas */
@media (prefers-reduced-motion: reduce) {
  .pieza, .sombra { animation: none; }
  .etiqueta { display: none; }
}
</style>
