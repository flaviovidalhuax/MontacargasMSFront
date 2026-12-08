<template>
  <section class="wrap seccion">
    <div class="no-print">
      <h1 class="titulo">Orden de servicio</h1>
      <p class="entrada">Llena los datos, firma en el recuadro y guarda el documento como PDF.</p>

      <v-form @submit.prevent>
        <div class="campos">
          <v-text-field id="cliente-num" v-model.trim="f.numeroCliente" label="Número de cliente" />
          <v-text-field id="empresa" v-model.trim="f.empresa" label="Nombre de la empresa" />
          <v-select id="accion" v-model="f.accion" :items="acciones" label="Acción" />
          <v-text-field id="costo" v-model="f.costo" label="Costo (MXN)" type="number" min="0" step="0.01" prefix="$" />
        </div>
        <v-textarea id="actividades" v-model="f.actividades" label="Actividades a realizar" rows="3" />

        <h2 class="subtitulo">Materiales</h2>
        <div v-for="(m, i) in f.materiales" :key="i" class="material">
          <v-text-field v-model.trim="m.nombre" label="Material" density="compact" hide-details />
          <v-text-field v-model="m.cantidad" label="Cantidad" density="compact" hide-details type="number" min="0" />
          <v-btn icon="mdi-delete" variant="text" aria-label="Quitar material" @click="f.materiales.splice(i, 1)" />
        </div>
        <v-btn class="my-3" prepend-icon="mdi-plus" variant="tonal" @click="f.materiales.push({ nombre: '', cantidad: '' })">Agregar material</v-btn>

        <v-text-field id="firmante" v-model.trim="f.firmante" label="Cliente que firma" class="mt-4" />

        <p class="etiqueta">Firma del cliente</p>
        <canvas ref="lienzo" class="firma" width="600" height="200" aria-label="Recuadro para firmar"
          @pointerdown="empezar" @pointermove="trazar" @pointerup="terminar" @pointerleave="terminar" />
        <div class="acciones mt-2">
          <v-btn variant="outlined" :disabled="guardada" @click="limpiar">Borrar firma</v-btn>
          <v-btn color="primary" prepend-icon="mdi-content-save" :disabled="!listo || guardada" :loading="guardando" @click="guardar">Guardar orden</v-btn>
          <v-btn variant="tonal" prepend-icon="mdi-file-pdf-box" :disabled="!listo" @click="imprimir">Guardar como PDF</v-btn>
          <v-btn v-if="guardada" variant="text" prepend-icon="mdi-plus" to="/orden">Nueva orden</v-btn>
        </div>
        <v-alert v-if="aviso" :type="avisoTipo" variant="tonal" class="mt-3">{{ aviso }}</v-alert>
        <p v-if="!listo" class="nota">Para guardar falta: empresa, cliente que firma y firma.</p>
        <p class="nota">En la ventana de impresión elige "Guardar como PDF" como destino.</p>
      </v-form>
    </div>

    <article class="documento" aria-label="Vista del documento">
      <header>
        <strong>Multiservicios Montacargas, S.A. de C.V.</strong>
        <span>Orden de servicio · {{ fecha }}</span>
      </header>
      <dl>
        <div><dt>Número de cliente</dt><dd>{{ f.numeroCliente || '—' }}</dd></div>
        <div><dt>Empresa</dt><dd>{{ f.empresa || '—' }}</dd></div>
        <div><dt>Acción</dt><dd>{{ f.accion }}</dd></div>
        <div><dt>Costo</dt><dd>{{ costoTexto }}</dd></div>
      </dl>
      <h3>Actividades a realizar</h3>
      <p class="actividades">{{ f.actividades || '—' }}</p>
      <h3>Materiales</h3>
      <table v-if="materialesUsados.length">
        <thead><tr><th>Material</th><th>Cantidad</th></tr></thead>
        <tbody><tr v-for="(m, i) in materialesUsados" :key="i"><td>{{ m.nombre }}</td><td>{{ m.cantidad }}</td></tr></tbody>
      </table>
      <p v-else>—</p>
      <div class="firmas">
        <div>
          <img v-if="firma" :src="firma" alt="Firma del cliente">
          <span v-else class="espacio" />
          <hr>
          <small>{{ f.firmante || 'Nombre del cliente' }}</small>
          <small>Cliente que firma</small>
        </div>
      </div>
    </article>
  </section>
</template>

<script setup lang="ts">
import { computed, onMounted, reactive, ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { crearOrden, obtenerOrden } from '@/data/api'

const acciones = ['Mantenimiento preventivo', 'Mantenimiento correctivo', 'Asesoría', 'Venta', 'Otro']
const f = reactive({
  numeroCliente: '',
  empresa: '',
  accion: acciones[0],
  actividades: '',
  costo: '',
  materiales: [{ nombre: '', cantidad: '' }],
  firmante: '',
})

const fecha = new Date().toLocaleDateString('es-MX', { year: 'numeric', month: 'long', day: 'numeric' })
const costoTexto = computed(() => f.costo === '' ? '—'
  : Number(f.costo).toLocaleString('es-MX', { style: 'currency', currency: 'MXN' }))
const materialesUsados = computed(() => f.materiales.filter(m => m.nombre))

// Firma
const lienzo = ref<HTMLCanvasElement>()
const firma = ref('')
let dibujando = false

function ctx () { return lienzo.value!.getContext('2d')! }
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
}
function terminar () {
  if (!dibujando) return
  dibujando = false
  firma.value = lienzo.value!.toDataURL('image/png')
}
function limpiar () {
  if (!lienzo.value) return
  ctx().clearRect(0, 0, lienzo.value!.width, lienzo.value!.height)
  firma.value = ''
}

onMounted(() => {
  const c = ctx()
  c.lineWidth = 3
  c.lineCap = 'round'
  c.lineJoin = 'round'
  c.strokeStyle = '#000'
})

const listo = computed(() => Boolean(f.empresa && f.firmante && firma.value))

// Guardar en el servidor / abrir una orden guardada (/orden?id=5)
const route = useRoute()
const guardando = ref(false)
const guardada = ref(false)
const aviso = ref('')
const avisoTipo = ref<'success' | 'error'>('success')

async function guardar () {
  guardando.value = true
  aviso.value = ''
  try {
    const o = await crearOrden({
      numeroCliente: f.numeroCliente,
      empresa: f.empresa,
      accion: f.accion,
      actividades: f.actividades,
      costo: f.costo === '' ? null : Number(f.costo),
      materiales: materialesUsados.value.map(m => ({ nombre: m.nombre, cantidad: m.cantidad === '' ? null : Number(m.cantidad) })),
      firmante: f.firmante,
      firma: firma.value,
    })
    guardada.value = true
    avisoTipo.value = 'success'
    aviso.value = `Orden #${o.id} guardada. Ya puedes guardarla como PDF.`
  } catch (e) {
    avisoTipo.value = 'error'
    aviso.value = e instanceof Error ? e.message : 'No se pudo guardar.'
  } finally {
    guardando.value = false
  }
}

function vaciar () {
  Object.assign(f, { numeroCliente: '', empresa: '', accion: acciones[0], actividades: '', costo: '', firmante: '' })
  f.materiales = [{ nombre: '', cantidad: '' }]
  if (lienzo.value) limpiar()
  firma.value = ''
  guardada.value = false
  aviso.value = ''
}

async function cargar (id: unknown) {
  vaciar()
  if (typeof id !== 'string') return
  try {
    const o = await obtenerOrden(Number(id))
    Object.assign(f, {
      numeroCliente: o.numeroCliente ?? '',
      empresa: o.empresa,
      accion: o.accion,
      actividades: o.actividades ?? '',
      costo: o.costo === null ? '' : String(o.costo),
      firmante: o.firmante,
    })
    f.materiales = o.materiales.map(m => ({ nombre: m.nombre, cantidad: m.cantidad === null ? '' : String(m.cantidad) }))
    firma.value = o.firma
    guardada.value = true
    avisoTipo.value = 'success'
    aviso.value = `Orden #${o.id} guardada el ${new Date(o.creadoEn).toLocaleString('es-MX')}.`
  } catch (e) {
    avisoTipo.value = 'error'
    aviso.value = e instanceof Error ? e.message : 'No se pudo abrir la orden.'
  }
}
watch(() => route.query.id, cargar, { immediate: true })
function imprimir () { window.print() }
</script>

<style scoped>
.campos { display: grid; gap: 0 16px; grid-template-columns: repeat(auto-fit, minmax(min(100%, 240px), 1fr)); }
.material { display: grid; grid-template-columns: 1fr 120px auto; gap: 8px; align-items: center; margin-bottom: 8px; }
.etiqueta { margin: 8px 0 4px; font-weight: 600; }
.firma { width: 100%; max-width: 600px; aspect-ratio: 3 / 1; background: #fff; border: 2px dashed #888; border-radius: 8px; touch-action: none; cursor: crosshair; display: block; }
.nota { margin-top: 8px; opacity: .75; font-size: .85rem; }

.documento { margin-top: 40px; padding: 28px; background: #fff; color: #111; border: 1px solid #bbb; border-radius: 8px; max-width: 820px; }
.documento header { display: flex; flex-wrap: wrap; justify-content: space-between; gap: 8px; border-bottom: 3px solid var(--ms-azul); padding-bottom: 10px; margin-bottom: 16px; }
.documento dl { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 12px; margin-bottom: 16px; }
.documento dt { font-size: .75rem; text-transform: uppercase; letter-spacing: .05em; color: #555; }
.documento dd { font-weight: 600; margin: 0; overflow-wrap: anywhere; }
.documento h3 { margin: 16px 0 6px; font-size: 1rem; }
.actividades { white-space: pre-wrap; overflow-wrap: anywhere; }
.documento table { width: 100%; border-collapse: collapse; }
.documento th, .documento td { border: 1px solid #999; padding: 6px 10px; text-align: left; }
.firmas { margin-top: 36px; display: flex; }
.firmas > div { width: 280px; max-width: 100%; display: flex; flex-direction: column; }
.firmas img { height: 90px; object-fit: contain; object-position: left bottom; }
.espacio { height: 90px; }
.firmas hr { border: 0; border-top: 1px solid #111; margin: 4px 0; }
</style>

<style>
@media print {
  .v-app-bar, .v-navigation-drawer, .v-footer, .flotante, .no-print { display: none !important; }
  .v-main { padding: 0 !important; }
  .documento { border: 0 !important; margin: 0 !important; max-width: none !important; padding: 0 !important; }
  body, .v-application { background: #fff !important; }
}
</style>
