<template>
  <section class="wrap seccion">
    <h1 class="titulo">Órdenes de servicio</h1>

    <div class="barra">
      <v-text-field id="buscar" v-model="q" label="Buscar por nombre del cliente o número de orden" prepend-inner-icon="mdi-magnify"
        clearable hide-details autofocus inputmode="search" @keyup.enter="buscar" @click:clear="q = ''" />
      <v-btn color="primary" size="large" @click="buscar">Buscar</v-btn>
      <v-btn variant="tonal" size="large" prepend-icon="mdi-plus" to="/orden">Nueva orden</v-btn>
    </div>

    <v-alert v-if="error" type="error" variant="tonal" class="my-4">{{ error }}</v-alert>
    <p v-else-if="!cargando && !ordenes.length" class="entrada mt-4">
      {{ q ? `No hay órdenes que coincidan con "${q}".` : 'Todavía no hay órdenes.' }}
    </p>

    <div v-if="ordenes.length" class="tabla">
      <table>
        <thead>
          <tr><th>No.</th><th>Fecha</th><th>Cliente</th><th>Equipo</th><th>Estado</th><th>Técnico</th><th /></tr>
        </thead>
        <tbody>
          <tr v-for="o in ordenes" :key="o.id">
            <td><strong>{{ o.numeroOrden }}</strong></td>
            <td>{{ o.fecha ? o.fecha.split('-').reverse().join('/') : '—' }}</td>
            <td>{{ o.empresa }}</td>
            <td>{{ [o.marca, o.modelo].filter(Boolean).join(' ') || '—' }}<span v-if="o.serie" class="serie"> · {{ o.serie }}</span></td>
            <td>
              <v-chip v-if="o.estadoEquipo" size="small" :color="o.estadoEquipo === 'DETENIDO' ? 'error' : 'success'" variant="tonal">
                {{ o.estadoEquipo === 'DETENIDO' ? 'Detenido' : 'Trabajando' }}
              </v-chip>
              <span v-else>—</span>
            </td>
            <td>{{ o.tecnico ?? '—' }}</td>
            <td class="acciones-fila">
              <v-btn size="small" variant="tonal" :to="{ path: '/orden', query: { id: o.id } }">Abrir</v-btn>
              <v-btn size="small" variant="tonal" prepend-icon="mdi-pencil" :to="{ path: '/orden', query: { id: o.id, editar: '1' } }">Editar</v-btn>
              <v-btn size="small" variant="text" icon="mdi-file-pdf-box" title="Descargar PDF" aria-label="Descargar PDF"
                :loading="bajando === o.id" @click="bajar(o)" />
              <v-btn size="small" variant="text" icon="mdi-printer" title="Imprimir" aria-label="Imprimir"
                :to="{ path: '/orden', query: { id: o.id, accion: 'imprimir' } }" />
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <p v-if="ordenes.length === 100" class="nota">Se muestran las 100 más recientes. Usa el buscador para encontrar otras.</p>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref, watch } from 'vue'
import { descargarPdfOrden, listarOrdenes, type OrdenResumen } from '@/data/api'

const q = ref('')
const ordenes = ref<OrdenResumen[]>([])
const cargando = ref(true)
const error = ref('')
const bajando = ref<number | null>(null)
let temporizador: number | undefined
let ultima = 0

async function buscar () {
  window.clearTimeout(temporizador)
  const mia = ++ultima
  cargando.value = true
  error.value = ''
  try {
    const r = await listarOrdenes((q.value ?? '').trim())
    if (mia === ultima) ordenes.value = r
  } catch (e) {
    if (mia === ultima) error.value = e instanceof Error ? e.message : 'No se pudieron cargar las órdenes.'
  } finally {
    if (mia === ultima) cargando.value = false
  }
}

async function bajar (o: OrdenResumen) {
  bajando.value = o.id
  error.value = ''
  try {
    await descargarPdfOrden(o.id, o.numeroOrden, o.empresa)
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'No se pudo descargar el PDF.'
  } finally {
    bajando.value = null
  }
}

// Busca solo mientras escribes (con una pausa de medio segundo)
watch(q, () => {
  window.clearTimeout(temporizador)
  temporizador = window.setTimeout(buscar, 500)
})
onMounted(buscar)
</script>

<style scoped>
.barra { display: flex; flex-wrap: wrap; gap: 12px; align-items: center; margin-bottom: 8px; }
.barra .v-input { flex: 1 1 280px; min-width: 0; }
.tabla { overflow-x: auto; margin-top: 16px; background: var(--ms-superficie); border: 1px solid var(--ms-borde); border-radius: 14px; box-shadow: var(--ms-sombra); }
table { width: 100%; border-collapse: collapse; }
th, td { padding: 12px 14px; text-align: left; border-bottom: 1px solid var(--ms-borde); white-space: nowrap; }
th { font-size: .72rem; font-weight: 700; letter-spacing: .08em; text-transform: uppercase; color: var(--ms-texto-suave); background: var(--ms-fondo-suave); }
tbody tr:hover { background: var(--ms-fondo-suave); }
tbody tr:last-child td { border-bottom: 0; }
.serie { color: var(--ms-texto-suave); }
.acciones-fila { display: flex; gap: 4px; align-items: center; }
.nota { margin-top: 12px; color: var(--ms-texto-suave); font-size: .85rem; }
</style>
