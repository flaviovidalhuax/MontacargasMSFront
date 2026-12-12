<template>
  <v-footer class="pie-sitio">
    <div class="wrap columnas">
      <div>
        <strong>{{ empresa.razonSocial }}</strong>
        <p v-if="empresa.direccion">{{ empresa.direccion }}</p>
        <p v-if="empresa.telefono">Tel. {{ empresa.telefono }}</p>
        <p v-if="empresa.correo">{{ empresa.correo }}</p>
        <p v-if="empresa.web">{{ empresa.web }}</p>
      </div>
      <nav>
        <router-link to="/mantenimiento">Mantenimiento</router-link>
        <router-link to="/venta">Venta</router-link>
        <router-link to="/galeria">Galería</router-link>
        <router-link to="/contacto">Contacto</router-link>
      </nav>
      <small>© {{ new Date().getFullYear() }} {{ empresa.nombre }}</small>
    </div>
  </v-footer>
</template>

<script setup lang="ts">
import { empresa } from '@/data/empresa'
</script>

<style scoped>
.pie-sitio { background: var(--ms-tinta); color: #fff; padding: 32px 0; flex: 0 0 auto; }
.columnas { display: flex; flex-wrap: wrap; gap: 24px; justify-content: space-between; }
nav { display: flex; flex-direction: column; gap: 6px; }
a { color: var(--ms-amarillo); text-decoration: none; }
small { width: 100%; opacity: .7; }
</style>
