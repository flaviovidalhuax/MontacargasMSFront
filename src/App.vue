<template>
  <v-app>
    <v-app-bar color="primary" density="comfortable" :elevation="4">
      <v-app-bar-nav-icon class="d-md-none" aria-label="Menú" @click="menu = !menu" />
      <v-app-bar-title><router-link to="/" class="marca-nombre">Montacargas <span>M&amp;S</span></router-link></v-app-bar-title>
      <div class="d-none d-md-flex">
        <v-btn v-for="e in enlaces" :key="e.to" :to="e.to">{{ e.title }}</v-btn>
      </div>
      <v-btn v-if="sesion" class="d-none d-md-flex" prepend-icon="mdi-logout" @click="cerrar">Salir</v-btn>
      <v-btn icon="mdi-theme-light-dark" aria-label="Cambiar tema" @click="theme.cycle()" />
    </v-app-bar>

    <v-navigation-drawer v-model="menu" temporary>
      <v-list :items="enlaces.map(e => ({ title: e.title, props: { to: e.to } }))" />
    </v-navigation-drawer>

    <v-main>
      <router-view v-slot="{ Component }">
        <Transition name="pagina" mode="out-in">
          <div :key="route.path">
            <component :is="Component" />
          </div>
        </Transition>
      </router-view>
    </v-main>

    <v-btn class="flotante" icon="mdi-whatsapp" color="green" size="large" aria-label="WhatsApp"
      :href="enlaceWhatsApp('Hola, quiero información sobre montacargas.')" target="_blank" />

    <Footer />
  </v-app>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useTheme } from 'vuetify'
import Footer from '@/components/Footer.vue'
import { enlaceWhatsApp } from '@/data/empresa'
import { esAdmin, salir, sesion } from '@/data/auth'

const route = useRoute()
const router = useRouter()
function cerrar () { salir(); router.push('/') }
const theme = useTheme()
const menu = ref(false)
const enlaces = computed(() => [
  { title: 'Inicio', to: '/' },
  { title: 'Mantenimiento', to: '/mantenimiento' },
  { title: 'Venta', to: '/venta' },
  { title: 'Renta', to: '/renta' },
  { title: 'Galería', to: '/galeria' },
  { title: 'Contacto', to: '/contacto' },
  ...(sesion.value
    ? [
        { title: 'Nueva orden', to: '/orden' },
        { title: 'Órdenes', to: '/ordenes' },
        ...(esAdmin.value ? [{ title: 'Catálogo', to: '/catalogo' }] : []),
      ]
    : [{ title: 'Acceso', to: '/acceso' }]),
])
</script>

<style scoped>
.flotante { position: fixed; right: 20px; bottom: 20px; z-index: 1000; box-shadow: 0 6px 18px rgba(0, 0, 0, .3); }
.marca-nombre { color: inherit; text-decoration: none; }
.marca-nombre span { color: var(--ms-amarillo); }
</style>
