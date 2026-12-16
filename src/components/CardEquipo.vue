<template>
  <article class="card">
    <div class="foto"><img :src="urlFotoCard(card.id)" :alt="card.titulo" loading="lazy"></div>
    <v-chip v-if="admin" class="tipo" size="small" :color="card.tipo === 'RENTA' ? 'secondary' : 'primary'" variant="flat">{{ card.tipo === 'RENTA' ? 'Renta' : 'Venta' }}</v-chip>
    <h3>{{ card.titulo }}</h3>

    <table>
      <tbody>
        <tr v-for="(c, i) in card.caracteristicas" :key="i">
          <th scope="row">{{ c.nombre }}</th>
          <td>{{ c.valor }}</td>
        </tr>
      </tbody>
    </table>

    <template v-if="card.datosAdicionales">
      <button type="button" class="enlace" :aria-expanded="abierto" @click="abierto = !abierto">Ver datos adicionales</button>
      <p v-if="abierto" class="extra">{{ card.datosAdicionales }}</p>
    </template>

    <v-btn v-if="admin" class="accion" color="error" variant="flat" rounded="pill" size="large" prepend-icon="mdi-delete" @click="$emit('borrar', card)">Eliminar</v-btn>
    <v-btn v-else class="accion cotiza" rounded="pill" size="large" :to="{ path: '/contacto', query: { interes: card.titulo } }">Cotiza</v-btn>
  </article>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { urlFotoCard, type CardEquipo } from '@/data/api'

defineProps<{ card: CardEquipo, admin?: boolean }>()
defineEmits<{ borrar: [card: CardEquipo] }>()

const abierto = ref(false)
</script>

<style scoped>
.card { --c-fondo: #f3f3f3; --c-fila: #ececec; --c-borde: #bdbdbd; --c-enlace: #1a3ea8;
  display: flex; flex-direction: column; gap: 16px; min-width: 0; padding: 0 0 24px; border-radius: 24px; background: var(--c-fondo); overflow: hidden;
  border: 1px solid var(--c-borde); box-shadow: var(--ms-sombra); transition: transform .2s ease, box-shadow .2s ease; }
.card:hover { transform: translateY(-3px); box-shadow: var(--ms-sombra-alta); }
.v-theme--dark .card { --c-fondo: #23272e; --c-fila: #2b3038; --c-borde: #4a505a; --c-enlace: #8fb0ff; }

.foto { aspect-ratio: 4 / 3; background: #fff; display: grid; place-items: center; padding: 12px; }
.foto img { max-width: 100%; max-height: 100%; object-fit: contain; }

h3 { min-height: 2.4em; display: flex; align-items: center; justify-content: center; padding: 0 20px; text-align: center; text-transform: uppercase; font-size: 1.35rem; line-height: 1.2; font-weight: 800; letter-spacing: -.01em; text-wrap: balance; overflow-wrap: anywhere; }

table { width: calc(100% - 40px); margin: 0 20px; border-collapse: collapse; border: 1px solid var(--c-borde); table-layout: fixed; }
tr:nth-child(odd) { background: var(--c-fila); }
th, td { padding: 14px 16px; text-align: left; vertical-align: top; font-size: .95rem; font-weight: 400; white-space: pre-line; overflow-wrap: anywhere; }
th { width: 38%; border-right: 1px solid var(--c-borde); }
tr + tr > * { border-top: 1px solid var(--c-borde); }

.enlace { align-self: center; background: none; border: 0; padding: 4px 8px; color: var(--c-enlace); font: inherit; font-weight: 700; text-decoration: underline; cursor: pointer; }
.extra { margin: 0 20px; white-space: pre-line; overflow-wrap: anywhere; font-size: .9rem; }

.accion { align-self: center; margin-top: auto; padding-inline: 48px; font-weight: 800; letter-spacing: .05em; }
.tipo { align-self: flex-start; margin: 0 16px 4px; }
.cotiza { background: var(--ms-amarillo); color: var(--ms-tinta); box-shadow: 0 3px 0 rgba(13, 27, 46, .25); }
@media (prefers-reduced-motion: reduce) { .card { transition: none; } .card:hover { transform: none; } }
</style>
