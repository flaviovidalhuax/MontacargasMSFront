<template>
  <section class="wrap seccion">
    <h1 class="titulo">Catálogo de montacargas</h1>
    <p class="entrada">Agrega o elimina las cards que se muestran en las páginas de Venta y Renta.</p>

    <v-form class="formulario panel" @submit.prevent="agregar">
      <h2 class="subtitulo">Nueva card</h2>

      <p class="etiqueta">¿Dónde se publica?</p>
      <v-radio-group v-model="f.tipo" inline hide-details class="mb-2">
        <v-radio label="Venta" value="VENTA" />
        <v-radio label="Renta" value="RENTA" />
      </v-radio-group>

      <v-text-field id="titulo" v-model="f.titulo" label="Título *" placeholder="Montacargas llantas rudomáticas (pequeños)" counter="120" maxlength="120" />

      <v-file-input id="foto" v-model="f.foto" label="Foto *" accept="image/jpeg,image/png,image/webp" prepend-icon="" prepend-inner-icon="mdi-camera"
        show-size hint="JPG, PNG o WEBP, hasta 5 MB" persistent-hint :error-messages="errorFoto" />
      <img v-if="vista" :src="vista" alt="Vista previa de la foto" class="vista">

      <p class="etiqueta">Características</p>
      <div v-for="(c, i) in f.caracteristicas" :key="i" class="fila">
        <v-text-field v-model="c.nombre" label="Nombre" density="compact" hide-details maxlength="80" />
        <v-textarea v-model="c.valor" label="Valor" density="compact" hide-details rows="1" auto-grow maxlength="500" />
        <v-btn icon="mdi-delete" variant="text" aria-label="Quitar característica" @click="f.caracteristicas.splice(i, 1)" />
      </div>
      <v-btn class="my-3" prepend-icon="mdi-plus" variant="tonal" :disabled="f.caracteristicas.length >= 20" @click="f.caracteristicas.push({ nombre: '', valor: '' })">Agregar característica</v-btn>

      <v-textarea id="extra" v-model="f.datosAdicionales" label='Datos adicionales (se muestran en "Ver datos adicionales")' rows="3" counter="3000" maxlength="3000" />

      <v-alert v-if="error" type="error" variant="tonal" class="mb-4">{{ error }}</v-alert>
      <v-alert v-if="exito" type="success" variant="tonal" class="mb-4">{{ exito }}</v-alert>

      <v-btn type="submit" color="primary" size="large" prepend-icon="mdi-plus" :loading="guardando">{{ f.tipo === 'RENTA' ? 'Agregar a renta' : 'Agregar a venta' }}</v-btn>
    </v-form>

    <h2 class="subtitulo mt-12">Cards publicadas</h2>
    <v-btn-toggle v-model="filtro" mandatory density="comfortable" color="primary" variant="outlined" divided class="mb-4">
      <v-btn value="TODAS">Todas ({{ cards.length }})</v-btn>
      <v-btn value="VENTA">Venta ({{ cuantas('VENTA') }})</v-btn>
      <v-btn value="RENTA">Renta ({{ cuantas('RENTA') }})</v-btn>
    </v-btn-toggle>
    <v-alert v-if="errorLista" type="error" variant="tonal" class="mb-4">{{ errorLista }}</v-alert>
    <p v-else-if="!cargando && !visibles.length" class="entrada">
      {{ cards.length ? 'No hay cards de este tipo.' : 'Todavía no hay cards. Agrega la primera con el formulario.' }}
    </p>
    <div v-else class="rejilla-cards">
      <CardEquipo v-for="c in visibles" :key="c.id" :card="c" admin @borrar="pedirBorrar" />
    </div>

    <v-dialog :model-value="!!porBorrar" max-width="440" @update:model-value="porBorrar = null">
      <v-card v-if="porBorrar" title="Eliminar card">
        <v-card-text>¿Eliminar "{{ porBorrar.titulo }}"? También se borra su foto. No se puede deshacer.</v-card-text>
        <v-card-actions>
          <v-spacer />
          <v-btn @click="porBorrar = null">Cancelar</v-btn>
          <v-btn color="error" variant="flat" :loading="borrando" @click="borrar">Eliminar</v-btn>
        </v-card-actions>
      </v-card>
    </v-dialog>
  </section>
</template>

<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, reactive, ref, watch } from 'vue'
import CardEquipo from '@/components/CardEquipo.vue'
import { borrarCard, crearCard, listarCatalogo, type CardEquipo as Card, type TipoCard } from '@/data/api'

const MAX_FOTO = 5 * 1024 * 1024

// Nombres sugeridos, como en el ejemplo; se pueden cambiar o quitar
function filasIniciales () {
  return [
    { nombre: 'Modelos', valor: '' },
    { nombre: 'Capacidad nominal', valor: '' },
    { nombre: 'Tipo de combustible', valor: '' },
  ]
}

const f = reactive({
  tipo: 'VENTA' as TipoCard,
  titulo: '',
  foto: undefined as File | undefined,
  caracteristicas: filasIniciales(),
  datosAdicionales: '',
})

const cards = ref<Card[]>([])
const filtro = ref<'TODAS' | TipoCard>('TODAS')
const visibles = computed(() => (filtro.value === 'TODAS' ? cards.value : cards.value.filter(c => c.tipo === filtro.value)))
const cuantas = (t: TipoCard) => cards.value.filter(c => c.tipo === t).length
const cargando = ref(true)
const errorLista = ref('')
const guardando = ref(false)
const error = ref('')
const exito = ref('')
const porBorrar = ref<Card | null>(null)
const borrando = ref(false)

// v-file-input entrega un File (o un arreglo en algunas versiones)
const archivo = computed<File | undefined>(() => (Array.isArray(f.foto) ? f.foto[0] : f.foto))
const errorFoto = computed(() => (archivo.value && archivo.value.size > MAX_FOTO ? 'La foto pesa más de 5 MB.' : ''))

const vista = ref('')
watch(archivo, a => {
  if (vista.value) URL.revokeObjectURL(vista.value)
  vista.value = a ? URL.createObjectURL(a) : ''
})
onBeforeUnmount(() => { if (vista.value) URL.revokeObjectURL(vista.value) })

async function cargar () {
  errorLista.value = ''
  try {
    cards.value = await listarCatalogo()
  } catch (e) {
    errorLista.value = e instanceof Error ? e.message : 'No se pudo cargar el catálogo.'
  } finally {
    cargando.value = false
  }
}

async function agregar () {
  error.value = ''
  exito.value = ''
  const caracteristicas = f.caracteristicas
    .map(c => ({ nombre: c.nombre.trim(), valor: c.valor.trim() }))
    .filter(c => c.nombre && c.valor)
  if (!f.titulo.trim()) { error.value = 'Escribe el título.'; return }
  if (!archivo.value) { error.value = 'Elige una foto.'; return }
  if (errorFoto.value) { error.value = errorFoto.value; return }
  if (!caracteristicas.length) { error.value = 'Llena al menos una característica (nombre y valor).'; return }

  guardando.value = true
  try {
    const c = await crearCard(
      { titulo: f.titulo.trim(), tipo: f.tipo, datosAdicionales: f.datosAdicionales.trim() || null, caracteristicas },
      archivo.value,
    )
    exito.value = `"${c.titulo}" se agregó a ${c.tipo === 'RENTA' ? 'Renta' : 'Venta'}.`
    filtro.value = c.tipo
    f.titulo = ''
    f.foto = undefined
    f.caracteristicas = filasIniciales()
    f.datosAdicionales = ''
    await cargar()
  } catch (e) {
    error.value = e instanceof Error ? e.message : 'No se pudo agregar la card.'
  } finally {
    guardando.value = false
  }
}

function pedirBorrar (c: Card) { porBorrar.value = c }

async function borrar () {
  if (!porBorrar.value) return
  borrando.value = true
  try {
    await borrarCard(porBorrar.value.id)
    porBorrar.value = null
    await cargar()
  } catch (e) {
    errorLista.value = e instanceof Error ? e.message : 'No se pudo eliminar.'
    porBorrar.value = null
  } finally {
    borrando.value = false
  }
}

onMounted(cargar)
</script>

<style scoped>
.formulario { max-width: 720px; }
.etiqueta { margin: 8px 0; font-weight: 600; }
.fila { display: grid; grid-template-columns: minmax(0, 1fr) minmax(0, 2fr) auto; gap: 8px; align-items: start; margin-bottom: 8px; }
.vista { display: block; max-width: 240px; max-height: 180px; margin: 8px 0 16px; border-radius: 8px; object-fit: contain; background: #fff; }
.rejilla-cards { display: grid; gap: 20px; grid-template-columns: repeat(auto-fill, minmax(min(100%, 320px), 1fr)); }
@media (max-width: 560px) { .fila { grid-template-columns: minmax(0, 1fr) auto; } .fila > :nth-child(2) { grid-column: 1 / -1; grid-row: 2; } }
</style>
