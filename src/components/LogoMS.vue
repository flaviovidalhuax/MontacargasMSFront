<script setup>
import logo from '@/assets/logo-ms.png'

defineProps({
  // Ancho del logo (cualquier unidad CSS). Se ajusta solo al alto.
  width: { type: String, default: '420px' },
  // Duración total del ciclo
  duration: { type: String, default: '8s' },
  // 'infinite' para repetir, o '1' para una sola vez
  iterations: { type: String, default: 'infinite' },
})
</script>

<template>
  <div
    class="logo-ms"
    role="img"
    aria-label="Multiservicios Montacargas, S.A. de C.V."
    :style="{ width, '--dur': duration, '--iter': iterations }"
  >
    <div class="l tx"><img :src="logo" alt="" /></div>
    <div class="l base"><img :src="logo" alt="" /></div>
    <div class="l ms"><img :src="logo" alt="" /></div>
    <div class="l bar"><img :src="logo" alt="" /></div>
    <div class="l fk"><div class="fkin"><img :src="logo" alt="" /></div></div>
  </div>
</template>

<style scoped>
.logo-ms {
  position: relative;
  aspect-ratio: 1260 / 1008;
  overflow: hidden;
  animation: fadeall var(--dur) linear var(--iter);
}
.l { position: absolute; inset: 0; opacity: 0; }
.l img { display: block; width: 100%; height: 100%; }
.fkin { width: 100%; height: 100%; animation: bob 0.35s ease-in-out 1.7s infinite alternate; }

/* Cada pieza muestra solo su parte de la misma imagen */
.tx img   { clip-path: inset(67.857% 15.079% 25.595% 12.698%); }
.base img { clip-path: inset(61.905% 15.079% 34.524% 49.841%); }
.ms img   { clip-path: inset(27.381% 15.079% 38.095% 49.841%); }
.bar img  { clip-path: inset(15.873% 15.079% 72.619% 49.841%); }
.fk img   { clip-path: inset(25.992% 50.159% 32.143% 12.698%); }

.fk   { transform-origin: 31.746% 67.46%;  animation: fk   var(--dur) linear      var(--iter) forwards; }
.ms   { transform-origin: 67.063% 44.643%; animation: ms   var(--dur) ease        var(--iter) forwards; }
.bar  { transform-origin: 66.667% 26.587%; animation: bar  var(--dur) ease        var(--iter) forwards; }
.base { transform-origin: 49.841% 63.492%; animation: base var(--dur) ease-in-out var(--iter) forwards; }
.tx   { animation: tx var(--dur) ease-out var(--iter) forwards; }

@keyframes fadeall {
  0%, 92% { opacity: 1; }
  98%, 100% { opacity: 0; }
}
@keyframes fk {
  0%   { opacity: 1; transform: translateX(-61.905%); animation-timing-function: cubic-bezier(.2, .7, .3, 1); }
  15%  { opacity: 1; transform: translateX(1.111%) rotate(-0.6deg); animation-timing-function: ease-in-out; }
  19%, 100% { opacity: 1; transform: translateX(0) rotate(0deg); }
}
@keyframes bob {
  to { transform: translateY(-0.198%); }
}
@keyframes ms {
  0%, 14% { opacity: 0; transform: translateY(8.929%) scale(.92); }
  26%     { opacity: 1; transform: translateY(-0.992%) scale(1.02); }
  31%, 100% { opacity: 1; transform: translateY(0) scale(1); }
}
@keyframes bar {
  0%, 24% { opacity: 0; transform: translateY(-14.881%); }
  33%     { opacity: 1; transform: translateY(0.992%) scaleY(.94); }
  37%, 100% { opacity: 1; transform: translateY(0) scaleY(1); }
}
@keyframes base {
  0%, 12% { opacity: 1; transform: scaleX(0); }
  26%, 100% { opacity: 1; transform: scaleX(1); }
}
@keyframes tx {
  0%, 34% { opacity: 0; transform: translateY(2.579%); }
  46%, 100% { opacity: 1; transform: translateY(0); }
}

/* Si el usuario prefiere menos movimiento, se muestra el logo fijo */
@media (prefers-reduced-motion: reduce) {
  .logo-ms, .l, .fkin { animation: none !important; }
  .l { opacity: 1 !important; transform: none !important; }
}
</style>
