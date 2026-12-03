<script setup>
import { computed } from 'vue'
import baseImg from '@/assets/montacargas-base.jpg'
import overlay from '@/assets/montacargas-partes.png'

const props = defineProps({
  // Ancho (cualquier unidad CSS). El alto se ajusta solo (cuadrado).
  width: { type: String, default: '50px' },
  // Duración del ciclo completo
  duration: { type: String, default: '15s' },
  // 'infinite' para repetir, o '1' para que se reproduzca una sola vez y quede fijo
  iterations: { type: String, default: 'infinite' },
})

const once = computed(() => props.iterations !== 'infinite')
</script>

<template>
  <div
    class="montacargas"
    :class="{ once }"
    role="img"
    aria-label="Montacargas con sus partes principales: Cabina, Asiento, Contrapeso, Eje de dirección, Eje de tracción, Horquillas, Carro portahorquillas, Rejilla de apoyo de carga, Volante de dirección, Mástil"
    :style="{ width, '--dur': duration, '--iter': iterations }"
  >
    <img class="base" :src="baseImg" alt="" />
    <img class="o cabinal" :src="overlay" alt="" />
    <img class="o cabinad" :src="overlay" alt="" />
    <img class="o cabinat" :src="overlay" alt="" />
    <img class="o asientol" :src="overlay" alt="" />
    <img class="o asientod" :src="overlay" alt="" />
    <img class="o asientot" :src="overlay" alt="" />
    <img class="o contrapesol" :src="overlay" alt="" />
    <img class="o contrapesod" :src="overlay" alt="" />
    <img class="o contrapesot" :src="overlay" alt="" />
    <img class="o ejedirl" :src="overlay" alt="" />
    <img class="o ejedird" :src="overlay" alt="" />
    <img class="o ejedirt" :src="overlay" alt="" />
    <img class="o traccl" :src="overlay" alt="" />
    <img class="o traccd" :src="overlay" alt="" />
    <img class="o tracct" :src="overlay" alt="" />
    <img class="o horql" :src="overlay" alt="" />
    <img class="o horqd" :src="overlay" alt="" />
    <img class="o horqt" :src="overlay" alt="" />
    <img class="o carrol" :src="overlay" alt="" />
    <img class="o carrod" :src="overlay" alt="" />
    <img class="o carrot" :src="overlay" alt="" />
    <img class="o rejillal" :src="overlay" alt="" />
    <img class="o rejillad" :src="overlay" alt="" />
    <img class="o rejillat" :src="overlay" alt="" />
    <img class="o volantel" :src="overlay" alt="" />
    <img class="o volanted" :src="overlay" alt="" />
    <img class="o volantet" :src="overlay" alt="" />
    <img class="o mastill" :src="overlay" alt="" />
    <img class="o mastild" :src="overlay" alt="" />
    <img class="o mastilt" :src="overlay" alt="" />
  </div>
</template>

<style scoped>
.montacargas {
  position: relative;
  aspect-ratio: 1 / 1;
  overflow: hidden;
  background: #ff5a0a;
  animation: stagefade var(--dur) linear var(--iter) both;
}
.montacargas.once { animation-name: stagein; }
.montacargas img { position: absolute; inset: 0; width: 100%; height: 100%; display: block; }

@keyframes stagefade {
  0% { opacity: 0; }
  4.167%, 93.333% { opacity: 1; }
  99.167%, 100% { opacity: 0; }
}
@keyframes stagein {
  0% { opacity: 0; }
  4.167%, 100% { opacity: 1; }
}

@keyframes cabinal { 0%, 7.500% { clip-path: inset(32.870% 57.222% 57.222% 42.778%); } 11.667%, 100% { clip-path: inset(32.870% 57.222% 57.222% 33.056%); } }
@keyframes cabinad { 0%, 11.250% { transform: scale(0); } 13.333% { transform: scale(1.3); } 14.583%, 100% { transform: scale(1); } }
@keyframes cabinat { 0%, 12.500% { opacity: 0; transform: translateY(0.926%); } 15.833%, 100% { opacity: 1; transform: translateY(0); } }
.cabinal { clip-path: inset(32.870% 57.222% 57.222% 42.778%); animation: cabinal var(--dur) ease-in-out var(--iter) both; }
.cabinad { clip-path: inset(32.315% 66.944% 65.000% 29.815%); transform-origin: 31.435% 33.657%; transform: scale(0); animation: cabinad var(--dur) ease-out var(--iter) both; }
.cabinat { clip-path: inset(31.852% 71.019% 66.204% 19.907%); opacity: 0; animation: cabinat var(--dur) ease-out var(--iter) both; }
@keyframes asientol { 0%, 12.083% { clip-path: inset(44.815% 57.222% 47.407% 42.778%); } 16.250%, 100% { clip-path: inset(44.815% 57.222% 47.407% 23.333%); } }
@keyframes asientod { 0%, 15.833% { transform: scale(0); } 17.917% { transform: scale(1.3); } 19.167%, 100% { transform: scale(1); } }
@keyframes asientot { 0%, 17.083% { opacity: 0; transform: translateY(0.926%); } 20.417%, 100% { opacity: 1; transform: translateY(0); } }
.asientol { clip-path: inset(44.815% 57.222% 47.407% 42.778%); animation: asientol var(--dur) ease-in-out var(--iter) both; }
.asientod { clip-path: inset(44.167% 76.667% 53.056% 20.093%); transform-origin: 21.713% 45.556%; transform: scale(0); animation: asientod var(--dur) ease-out var(--iter) both; }
.asientot { clip-path: inset(43.796% 80.185% 54.259% 9.630%); opacity: 0; animation: asientot var(--dur) ease-out var(--iter) both; }
@keyframes contrapesol { 0%, 16.667% { clip-path: inset(56.667% 70.370% 40.000% 29.630%); } 20.833%, 100% { clip-path: inset(56.667% 70.370% 40.000% 20.370%); } }
@keyframes contrapesod { 0%, 20.417% { transform: scale(0); } 22.500% { transform: scale(1.3); } 23.750%, 100% { transform: scale(1); } }
@keyframes contrapesot { 0%, 21.667% { opacity: 0; transform: translateY(0.926%); } 25.000%, 100% { opacity: 1; transform: translateY(0); } }
.contrapesol { clip-path: inset(56.667% 70.370% 40.000% 29.630%); animation: contrapesol var(--dur) ease-in-out var(--iter) both; }
.contrapesod { clip-path: inset(57.870% 79.630% 39.352% 17.130%); transform-origin: 18.750% 59.259%; transform: scale(0); animation: contrapesod var(--dur) ease-out var(--iter) both; }
.contrapesot { clip-path: inset(56.944% 83.333% 38.241% 5.833%); opacity: 0; animation: contrapesot var(--dur) ease-out var(--iter) both; }
@keyframes ejedirl { 0%, 21.250% { clip-path: inset(71.759% 70.370% 25.926% 29.630%); } 25.417%, 100% { clip-path: inset(71.759% 70.370% 25.926% 24.074%); } }
@keyframes ejedird { 0%, 25.000% { transform: scale(0); } 27.083% { transform: scale(1.3); } 28.333%, 100% { transform: scale(1); } }
@keyframes ejedirt { 0%, 26.250% { opacity: 0; transform: translateY(0.926%); } 29.583%, 100% { opacity: 1; transform: translateY(0); } }
.ejedirl { clip-path: inset(71.759% 70.370% 25.926% 29.630%); animation: ejedirl var(--dur) ease-in-out var(--iter) both; }
.ejedird { clip-path: inset(71.944% 75.926% 25.278% 20.833%); transform-origin: 22.454% 73.333%; transform: scale(0); animation: ejedird var(--dur) ease-out var(--iter) both; }
.ejedirt { clip-path: inset(71.111% 79.352% 24.074% 7.963%); opacity: 0; animation: ejedirt var(--dur) ease-out var(--iter) both; }
@keyframes traccl { 0%, 25.833% { clip-path: inset(71.759% 47.500% 14.352% 52.500%); } 30.000%, 100% { clip-path: inset(71.759% 47.500% 14.352% 34.352%); } }
@keyframes traccd { 0%, 29.583% { transform: scale(0); } 31.667% { transform: scale(1.3); } 32.917%, 100% { transform: scale(1); } }
@keyframes tracct { 0%, 30.833% { opacity: 0; transform: translateY(0.926%); } 34.167%, 100% { opacity: 1; transform: translateY(0); } }
.traccl { clip-path: inset(71.759% 47.500% 14.352% 52.500%); animation: traccl var(--dur) ease-in-out var(--iter) both; }
.traccd { clip-path: inset(83.241% 65.648% 13.981% 31.111%); transform-origin: 32.731% 84.630%; transform: scale(0); animation: traccd var(--dur) ease-out var(--iter) both; }
.tracct { clip-path: inset(83.241% 69.907% 11.944% 17.963%); opacity: 0; animation: tracct var(--dur) ease-out var(--iter) both; }
@keyframes horql { 0%, 30.417% { clip-path: inset(80.741% 27.778% 19.259% 67.315%); } 34.583%, 100% { clip-path: inset(75.185% 27.778% 19.259% 67.315%); } }
@keyframes horqd { 0%, 34.167% { transform: scale(0); } 36.250% { transform: scale(1.3); } 37.500%, 100% { transform: scale(1); } }
@keyframes horqt { 0%, 35.417% { opacity: 0; transform: translateY(0.926%); } 38.750%, 100% { opacity: 1; transform: translateY(0); } }
.horql { clip-path: inset(80.741% 27.778% 19.259% 67.315%); animation: horql var(--dur) ease-in-out var(--iter) both; }
.horqd { clip-path: inset(80.648% 28.981% 16.111% 68.241%); transform-origin: 69.630% 82.269%; transform: scale(0); animation: horqd var(--dur) ease-out var(--iter) both; }
.horqt { clip-path: inset(81.667% 12.593% 16.111% 72.500%); opacity: 0; animation: horqt var(--dur) ease-out var(--iter) both; }
@keyframes carrol { 0%, 35.000% { clip-path: inset(65.370% 34.444% 29.630% 65.556%); } 39.167%, 100% { clip-path: inset(65.370% 23.056% 29.630% 65.556%); } }
@keyframes carrod { 0%, 38.750% { transform: scale(0); } 40.833% { transform: scale(1.3); } 42.083%, 100% { transform: scale(1); } }
@keyframes carrot { 0%, 40.000% { opacity: 0; transform: translateY(0.926%); } 43.333%, 100% { opacity: 1; transform: translateY(0); } }
.carrol { clip-path: inset(65.370% 34.444% 29.630% 65.556%); animation: carrol var(--dur) ease-in-out var(--iter) both; }
.carrod { clip-path: inset(68.241% 19.815% 28.981% 76.944%); transform-origin: 78.565% 69.630%; transform: scale(0); animation: carrod var(--dur) ease-out var(--iter) both; }
.carrot { clip-path: inset(67.037% 1.667% 27.870% 80.926%); opacity: 0; animation: carrot var(--dur) ease-out var(--iter) both; }
@keyframes rejillal { 0%, 39.583% { clip-path: inset(55.833% 32.593% 42.407% 67.407%); } 43.750%, 100% { clip-path: inset(55.833% 21.204% 42.407% 67.407%); } }
@keyframes rejillad { 0%, 43.333% { transform: scale(0); } 45.417% { transform: scale(1.3); } 46.667%, 100% { transform: scale(1); } }
@keyframes rejillat { 0%, 44.583% { opacity: 0; transform: translateY(0.926%); } 47.917%, 100% { opacity: 1; transform: translateY(0); } }
.rejillal { clip-path: inset(55.833% 32.593% 42.407% 67.407%); animation: rejillal var(--dur) ease-in-out var(--iter) both; }
.rejillad { clip-path: inset(55.556% 17.963% 41.667% 78.796%); transform-origin: 80.417% 56.944%; transform: scale(0); animation: rejillad var(--dur) ease-out var(--iter) both; }
.rejillat { clip-path: inset(53.056% 4.630% 39.259% 82.222%); opacity: 0; animation: rejillat var(--dur) ease-out var(--iter) both; }
@keyframes volantel { 0%, 44.167% { clip-path: inset(42.593% 48.889% 46.759% 51.111%); } 48.333%, 100% { clip-path: inset(42.593% 25.185% 46.759% 51.111%); } }
@keyframes volanted { 0%, 47.917% { transform: scale(0); } 50.000% { transform: scale(1.3); } 51.250%, 100% { transform: scale(1); } }
@keyframes volantet { 0%, 49.167% { opacity: 0; transform: translateY(0.926%); } 52.500%, 100% { opacity: 1; transform: translateY(0); } }
.volantel { clip-path: inset(42.593% 48.889% 46.759% 51.111%); animation: volantel var(--dur) ease-in-out var(--iter) both; }
.volanted { clip-path: inset(41.944% 21.944% 55.278% 74.815%); transform-origin: 76.435% 43.333%; transform: scale(0); animation: volanted var(--dur) ease-out var(--iter) both; }
.volantet { clip-path: inset(40.741% 7.222% 54.444% 78.056%); opacity: 0; animation: volantet var(--dur) ease-out var(--iter) both; }
@keyframes mastill { 0%, 48.750% { clip-path: inset(41.204% 30.556% 58.796% 65.741%); } 52.917%, 100% { clip-path: inset(35.556% 30.556% 58.796% 65.741%); } }
@keyframes mastild { 0%, 52.500% { transform: scale(0); } 54.583% { transform: scale(1.3); } 55.833%, 100% { transform: scale(1); } }
@keyframes mastilt { 0%, 53.750% { opacity: 0; transform: translateY(0.926%); } 57.083%, 100% { opacity: 1; transform: translateY(0); } }
.mastill { clip-path: inset(41.204% 30.556% 58.796% 65.741%); animation: mastill var(--dur) ease-in-out var(--iter) both; }
.mastild { clip-path: inset(32.315% 30.463% 64.444% 66.759%); transform-origin: 68.148% 33.935%; transform: scale(0); animation: mastild var(--dur) ease-out var(--iter) both; }
.mastilt { clip-path: inset(31.389% 20.648% 66.204% 70.741%); opacity: 0; animation: mastilt var(--dur) ease-out var(--iter) both; }

/* Si el usuario prefiere menos movimiento, se muestra todo fijo */
@media (prefers-reduced-motion: reduce) {
  .montacargas, .montacargas img { animation: none !important; }
  .montacargas .o { opacity: 1 !important; transform: none !important; clip-path: none !important; }
}
</style>
