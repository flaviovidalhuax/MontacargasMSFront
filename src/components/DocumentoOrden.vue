<template>
  <article class="documento" aria-label="Orden de servicio">
    <header class="cabecera">
      <img :src="logo" alt="Multiservicios Montacargas" class="logo">
      <div class="empresa">
        <p>{{ empresa.direccion }}</p>
        <p v-if="empresa.telefono">Tel. {{ empresa.telefono }}</p>
        <p v-if="empresa.web">{{ empresa.web }}</p>
        <p v-if="empresa.correo">{{ empresa.correo }}</p>
      </div>
      <div class="numero">
        <strong>Orden de Servicio</strong>
        <span>{{ orden.numeroOrden || 'Nº pendiente' }}</span>
      </div>
    </header>

    <div class="rejilla-campos">
      <div class="campo ancho"><b>Cliente</b><span>{{ orden.empresa }}</span></div>
      <div class="campo"><b>Fecha</b><span>{{ fecha }}</span></div>
      <div class="campo ancho"><b>Servicio requerido por</b><span>{{ orden.servicioRequeridoPor }}</span></div>
      <div class="campo"><b>Hora de entrada</b><span>{{ hora(orden.horaEntrada) }}</span></div>
      <div class="campo"><b>Hora de salida</b><span>{{ hora(orden.horaSalida) }}</span></div>

      <div class="campo"><b>Marca</b><span>{{ orden.marca }}</span></div>
      <div class="campo"><b>Modelo</b><span>{{ orden.modelo }}</span></div>
      <div class="campo"><b>Serie</b><span>{{ orden.serie }}</span></div>
      <div class="campo"><b>No. equipo</b><span>{{ orden.noEquipo }}</span></div>
      <div class="campo"><b>Motor</b><span>{{ orden.motor }}</span></div>
      <div class="campo"><b>Llantas (medida/estado)</b><span>{{ orden.llantas }}</span></div>
      <div class="campo"><b>Capacidad</b><span>{{ orden.capacidad }}</span></div>
      <div class="campo"><b>Horómetro</b><span>{{ orden.horometro }}</span></div>
    </div>

    <div class="estado">
      <div class="estado-t">Descripción de la falla: seleccionar uno</div>
      <div :class="{ marcado: orden.estadoEquipo === 'TRABAJANDO' }">Trabajando <i>{{ orden.estadoEquipo === 'TRABAJANDO' ? '✔' : '' }}</i></div>
      <div :class="{ marcado: orden.estadoEquipo === 'DETENIDO' }">Detenido <i>{{ orden.estadoEquipo === 'DETENIDO' ? '✔' : '' }}</i></div>
    </div>

    <section class="bloque"><h3>Descripción de la falla</h3><p>{{ orden.descripcionFalla }}</p></section>
    <section class="bloque"><h3>Acción correctiva</h3><p>{{ orden.accionCorrectiva }}</p></section>

    <section v-if="materiales.length || orden.costo" class="bloque">
      <h3>Refacciones y costo</h3>
      <table v-if="materiales.length">
        <thead><tr><th>Material</th><th>Cantidad</th></tr></thead>
        <tbody><tr v-for="(m, i) in materiales" :key="i"><td>{{ m.nombre }}</td><td>{{ m.cantidad }}</td></tr></tbody>
      </table>
      <p v-if="orden.costo">Costo: <strong>{{ costo }}</strong></p>
    </section>

    <section class="bloque"><h3>Comentarios</h3><p>{{ orden.comentarios }}</p></section>

    <div class="firmas">
      <div>
        <img v-if="orden.firmaTecnico" :src="orden.firmaTecnico" alt="Firma del técnico">
        <span v-else class="espacio" />
        <hr>
        <small><b>Técnico</b> {{ orden.tecnico }}</small>
      </div>
      <div>
        <img v-if="orden.firma" :src="orden.firma" alt="Firma de recibo de conformidad">
        <span v-else class="espacio" />
        <hr>
        <small><b>Recibo de conformidad</b> {{ orden.firmante }}</small>
      </div>
    </div>
  </article>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import logo from '@/assets/logo-ms.png'
import { empresa } from '@/data/empresa'

export interface DatosOrden {
  numeroOrden: string
  fecha: string
  horaEntrada: string
  horaSalida: string
  empresa: string
  servicioRequeridoPor: string
  marca: string
  modelo: string
  serie: string
  noEquipo: string
  motor: string
  llantas: string
  capacidad: string
  horometro: string
  estadoEquipo: string
  descripcionFalla: string
  accionCorrectiva: string
  comentarios: string
  costo: string
  materiales: { nombre: string, cantidad: string }[]
  tecnico: string
  firmaTecnico: string
  firmante: string
  firma: string
}

const props = defineProps<{ orden: DatosOrden }>()

const fecha = computed(() => {
  const [a, m, d] = props.orden.fecha.split('-')
  return a && m && d ? `${d}/${m}/${a}` : ''
})
const hora = (h: string) => h.slice(0, 5)
const materiales = computed(() => props.orden.materiales.filter(m => m.nombre))
const costo = computed(() => Number(props.orden.costo).toLocaleString('es-MX', { style: 'currency', currency: 'MXN' }))
</script>

<style scoped>
.documento { margin-top: 32px; padding: 24px; background: #fff; color: #111; border: 1px solid #bbb; border-radius: 8px; max-width: 820px; font-size: .9rem; }
.cabecera { display: grid; grid-template-columns: 110px 1fr auto; gap: 16px; align-items: center; margin-bottom: 14px; }
.logo { width: 110px; height: auto; max-width: 100%; }
.empresa { font-size: .78rem; line-height: 1.35; text-align: center; }
.empresa p { margin: 0; }
.numero { display: flex; flex-direction: column; align-items: flex-end; gap: 2px; }
.numero span { color: #b3261e; font-size: 1.4rem; font-weight: 700; }

.rejilla-campos { display: grid; grid-template-columns: repeat(auto-fit, minmax(150px, 1fr)); gap: 8px 16px; margin-bottom: 12px; }
.campo { display: flex; flex-direction: column; border-bottom: 1px solid #333; min-height: 38px; min-width: 0; }
.campo.ancho { grid-column: span 2; }
.campo b { font-size: .68rem; font-weight: 600; text-transform: uppercase; letter-spacing: .03em; color: #444; }
.campo span { overflow-wrap: anywhere; font-weight: 500; }

.estado { display: grid; grid-template-columns: 2fr 1fr 1fr; border: 2px solid #1a3d7c; margin-bottom: 12px; }
.estado > div { padding: 6px 10px; font-weight: 700; font-size: .78rem; text-transform: uppercase; display: flex; justify-content: space-between; }
.estado > div + div { border-left: 2px solid #1a3d7c; }
.estado .marcado { background: #e8f0fe; }
.estado i { font-style: normal; color: #0b6b2d; }

.bloque { margin-bottom: 10px; }
.bloque h3 { font-size: .72rem; text-transform: uppercase; letter-spacing: .04em; color: #1a3d7c; margin: 0 0 2px; }
.bloque p { margin: 0; white-space: pre-wrap; overflow-wrap: anywhere; min-height: 3.2em; border-bottom: 1px solid #333; }
.bloque table { width: 100%; border-collapse: collapse; margin-bottom: 4px; }
.bloque th, .bloque td { border: 1px solid #999; padding: 4px 8px; text-align: left; }

.firmas { display: grid; grid-template-columns: 1fr 1fr; gap: 28px; margin-top: 22px; }
.firmas > div { display: flex; flex-direction: column; min-width: 0; }
.firmas img { height: 80px; object-fit: contain; object-position: left bottom; }
.espacio { height: 80px; }
.firmas hr { border: 0; border-top: 1px solid #111; margin: 4px 0; }

@media (max-width: 560px) {
  .cabecera { grid-template-columns: 80px 1fr; }
  .numero { grid-column: 1 / -1; align-items: flex-start; }
  .firmas { grid-template-columns: 1fr; }
}
@media print {
  .documento { border: 0; margin: 0; padding: 0; max-width: none; border-radius: 0; font-size: 10.5pt; }
  .cabecera { grid-template-columns: 110px 1fr auto; }
  .firmas { grid-template-columns: 1fr 1fr; }
}
</style>
