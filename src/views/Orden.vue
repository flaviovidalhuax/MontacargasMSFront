<template>
  <section class="wrap seccion">
    <div class="no-print">
      <h1 class="titulo">{{ soloLectura ? `Orden de servicio ${f.numeroOrden}` : 'Nueva orden de servicio' }}</h1>
      <p v-if="!soloLectura" class="entrada">Llena el formato, firma y guarda. Después puedes guardarlo como PDF.</p>

      <v-alert v-if="aviso" :type="avisoTipo" variant="tonal" class="mb-4">{{ aviso }}</v-alert>

      <div v-if="soloLectura" class="acciones mb-2">
        <v-btn color="primary" prepend-icon="mdi-file-pdf-box" @click="imprimir">Guardar como PDF</v-btn>
        <v-btn variant="tonal" prepend-icon="mdi-plus" to="/orden">Nueva orden</v-btn>
        <v-btn variant="text" prepend-icon="mdi-magnify" to="/ordenes">Buscar órdenes</v-btn>
      </div>

      <v-form v-else @submit.prevent="guardar">
        <div class="campos">
          <v-text-field id="numeroOrden" v-model="f.numeroOrden" label="No. de orden" type="number" min="1"
            hint="Déjalo vacío para asignar el siguiente" persistent-hint />
          <v-text-field id="fecha" v-model="f.fecha" label="Fecha" type="date" />
          <v-text-field id="horaEntrada" v-model="f.horaEntrada" label="Hora de entrada" type="time" />
          <v-text-field id="horaSalida" v-model="f.horaSalida" label="Hora de salida" type="time" />
        </div>
        <div class="campos">
          <v-text-field id="empresa" v-model="f.empresa" label="Cliente *" />
          <v-text-field id="servicioRequeridoPor" v-model="f.servicioRequeridoPor" label="Servicio requerido por" />
        </div>

        <h2 class="subtitulo">Equipo</h2>
        <div class="campos">
          <v-text-field id="marca" v-model="f.marca" label="Marca" />
          <v-text-field id="modelo" v-model="f.modelo" label="Modelo" />
          <v-text-field id="serie" v-model="f.serie" label="Serie" />
          <v-text-field id="noEquipo" v-model="f.noEquipo" label="No. equipo" />
          <v-text-field id="motor" v-model="f.motor" label="Motor" />
          <v-text-field id="llantas" v-model="f.llantas" label="Llantas (medida/estado)" />
          <v-text-field id="capacidad" v-model="f.capacidad" label="Capacidad" />
          <v-text-field id="horometro" v-model="f.horometro" label="Horómetro" />
        </div>

        <p class="etiqueta">Estado del equipo (seleccionar uno)</p>
        <v-radio-group v-model="f.estadoEquipo" inline hide-details>
          <v-radio label="Trabajando" value="TRABAJANDO" />
          <v-radio label="Detenido" value="DETENIDO" />
        </v-radio-group>

        <v-textarea id="descripcionFalla" v-model="f.descripcionFalla" label="Descripción de la falla" rows="3" class="mt-4" />
        <v-textarea id="accionCorrectiva" v-model="f.accionCorrectiva" label="Acción correctiva" rows="4" />
        <v-textarea id="comentarios" v-model="f.comentarios" label="Comentarios" rows="2" />

        <div class="campos">
          <div>
            <v-text-field id="tecnico" v-model="f.tecnico" label="Técnico" />
            <FirmaPad v-model="f.firmaTecnico" etiqueta="Firma del técnico" />
          </div>
          <div>
            <v-text-field id="firmante" v-model="f.firmante" label="Recibo de conformidad: nombre de quien firma" />
            <FirmaPad v-model="f.firma" etiqueta="Firma de conformidad del cliente" />
          </div>
        </div>

        <div class="acciones mt-4">
          <v-btn type="submit" color="primary" size="large" prepend-icon="mdi-content-save" :loading="guardando" :disabled="!f.empresa.trim()">Guardar orden</v-btn>
        </div>
        <p v-if="!f.empresa.trim()" class="nota">Para guardar falta el nombre del cliente.</p>
      </v-form>
    </div>

    <DocumentoOrden :orden="f" />
  </section>
</template>

<script setup lang="ts">
import { reactive, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import DocumentoOrden from '@/components/DocumentoOrden.vue'
import FirmaPad from '@/components/FirmaPad.vue'
import { crearOrden, obtenerOrden, type OrdenNueva } from '@/data/api'

function hoy () {
  return new Date(Date.now() - new Date().getTimezoneOffset() * 60000).toISOString().slice(0, 10)
}

function vacio () {
  return {
    numeroOrden: '',
    fecha: hoy(),
    horaEntrada: '',
    horaSalida: '',
    empresa: '',
    servicioRequeridoPor: '',
    marca: '',
    modelo: '',
    serie: '',
    noEquipo: '',
    motor: '',
    llantas: '',
    capacidad: '',
    horometro: '',
    estadoEquipo: '',
    descripcionFalla: '',
    accionCorrectiva: '',
    comentarios: '',
    tecnico: '',
    firmaTecnico: '',
    firmante: '',
    firma: '',
  }
}

const f = reactive(vacio())
const route = useRoute()
const router = useRouter()
const guardando = ref(false)
const soloLectura = ref(false)
const aviso = ref('')
const avisoTipo = ref<'success' | 'error'>('success')

const nulo = (s: string | null | undefined) => (s && s.trim() !== '' ? s.trim() : null)
const num = (s: string) => (s === '' || s === null ? null : Number(s))

async function guardar () {
  guardando.value = true
  aviso.value = ''
  try {
    const datos: OrdenNueva = {
      numeroOrden: num(f.numeroOrden),
      fecha: nulo(f.fecha),
      horaEntrada: nulo(f.horaEntrada),
      horaSalida: nulo(f.horaSalida),
      empresa: f.empresa.trim(),
      servicioRequeridoPor: nulo(f.servicioRequeridoPor),
      marca: nulo(f.marca),
      modelo: nulo(f.modelo),
      serie: nulo(f.serie),
      noEquipo: nulo(f.noEquipo),
      motor: nulo(f.motor),
      llantas: nulo(f.llantas),
      capacidad: nulo(f.capacidad),
      horometro: nulo(f.horometro),
      estadoEquipo: f.estadoEquipo === 'TRABAJANDO' || f.estadoEquipo === 'DETENIDO' ? f.estadoEquipo : null,
      descripcionFalla: nulo(f.descripcionFalla),
      accionCorrectiva: nulo(f.accionCorrectiva),
      comentarios: nulo(f.comentarios),
      tecnico: nulo(f.tecnico),
      firmaTecnico: nulo(f.firmaTecnico),
      firmante: nulo(f.firmante),
      firma: nulo(f.firma),
    }
    const o = await crearOrden(datos)
    router.replace({ path: '/orden', query: { id: String(o.id) } })
  } catch (e) {
    avisoTipo.value = 'error'
    aviso.value = e instanceof Error ? e.message : 'No se pudo guardar.'
  } finally {
    guardando.value = false
  }
}

async function cargar (id: unknown) {
  Object.assign(f, vacio())
  soloLectura.value = false
  aviso.value = ''
  if (typeof id !== 'string') return
  try {
    const o = await obtenerOrden(Number(id))
    const t = (s: string | null) => s ?? ''
    Object.assign(f, {
      numeroOrden: String(o.numeroOrden),
      fecha: t(o.fecha),
      horaEntrada: t(o.horaEntrada).slice(0, 5),
      horaSalida: t(o.horaSalida).slice(0, 5),
      empresa: o.empresa,
      servicioRequeridoPor: t(o.servicioRequeridoPor),
      marca: t(o.marca),
      modelo: t(o.modelo),
      serie: t(o.serie),
      noEquipo: t(o.noEquipo),
      motor: t(o.motor),
      llantas: t(o.llantas),
      capacidad: t(o.capacidad),
      horometro: t(o.horometro),
      estadoEquipo: t(o.estadoEquipo),
      descripcionFalla: t(o.descripcionFalla),
      accionCorrectiva: t(o.accionCorrectiva),
      comentarios: t(o.comentarios),
      tecnico: t(o.tecnico),
      firmaTecnico: t(o.firmaTecnico),
      firmante: t(o.firmante),
      firma: t(o.firma),
    })
    soloLectura.value = true
    avisoTipo.value = 'success'
    aviso.value = `Orden ${o.numeroOrden} guardada el ${new Date(o.creadoEn).toLocaleString('es-MX')}.`
  } catch (e) {
    avisoTipo.value = 'error'
    aviso.value = e instanceof Error ? e.message : 'No se pudo abrir la orden.'
  }
}

function imprimir () { window.print() }

watch(() => route.query.id, cargar, { immediate: true })
</script>

<style scoped>
.campos { display: grid; gap: 0 16px; grid-template-columns: repeat(auto-fit, minmax(min(100%, 230px), 1fr)); }
.etiqueta { margin: 8px 0 0; font-weight: 600; }
.nota { margin-top: 8px; opacity: .75; font-size: .85rem; }
</style>

<style>
@media print {
  .v-app-bar, .v-navigation-drawer, .v-footer, .flotante, .no-print { display: none !important; }
  .v-main { padding: 0 !important; }
  body, .v-application { background: #fff !important; }
  .documento { margin: 0 !important; }
}
</style>
