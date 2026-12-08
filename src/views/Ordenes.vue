<template>
  <section class="wrap seccion">
    <h1 class="titulo">Órdenes guardadas</h1>
    <v-alert v-if="error" type="error" variant="tonal" class="mb-4">{{ error }}</v-alert>
    <p v-else-if="!cargando && !ordenes.length" class="entrada">Todavía no hay órdenes. <router-link to="/orden">Crea la primera.</router-link></p>

    <div v-if="ordenes.length" class="tabla">
      <table>
        <thead>
          <tr><th>#</th><th>Fecha</th><th>Empresa</th><th>Cliente</th><th>Acción</th><th class="num">Costo</th><th /></tr>
        </thead>
        <tbody>
          <tr v-for="o in ordenes" :key="o.id">
            <td>{{ o.id }}</td>
            <td>{{ new Date(o.creadoEn).toLocaleString('es-MX') }}</td>
            <td>{{ o.empresa }}</td>
            <td>{{ o.numeroCliente ?? '—' }}</td>
            <td>{{ o.accion }}</td>
            <td class="num">{{ o.costo === null ? '—' : o.costo.toLocaleString('es-MX', { style: 'currency', currency: 'MXN' }) }}</td>
            <td><v-btn size="small" variant="tonal" :to="{ path: '/orden', query: { id: o.id } }">Abrir</v-btn></td>
          </tr>
        </tbody>
      </table>
    </div>
  </section>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { listarOrdenes, type OrdenResumen } from '@/data/api'

const ordenes = ref<OrdenResumen[]>([])
const cargando = ref(true)
const error = ref('')

onMounted(async () => {
  try {
    ordenes.value = await listarOrdenes()
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'No se pudieron cargar las órdenes.'
  } finally {
    cargando.value = false
  }
})
</script>

<style scoped>
.tabla { overflow-x: auto; }
table { width: 100%; border-collapse: collapse; }
th, td { padding: 10px 12px; text-align: left; border-bottom: 1px solid rgba(128, 128, 128, .3); white-space: nowrap; }
.num { text-align: right; font-variant-numeric: tabular-nums; }
</style>
