<template>
  <v-footer class="pie-sitio">
    <div class="wrap columnas">
      <div class="col marca">
        <strong>{{ empresa.razonSocial }}</strong>
        <p v-if="empresa.direccion">{{ empresa.direccion }}</p>
      </div>
      <nav class="col" aria-label="Secciones del sitio">
        <h2>Sitio</h2>
        <router-link to="/mantenimiento">Mantenimiento</router-link>
        <router-link to="/venta">Venta</router-link>
        <router-link to="/renta">Renta</router-link>
        <router-link to="/galeria">Galería</router-link>
        <router-link to="/contacto">Contacto</router-link>
      </nav>
      <div class="col">
        <h2>Contacto</h2>
        <a v-if="empresa.telefono" :href="`tel:${empresa.telefono}`">Tel. {{ empresa.telefono }}</a>
        <a v-if="empresa.correo" :href="`mailto:${empresa.correo}`">{{ empresa.correo }}</a>
        <p v-if="empresa.web">{{ empresa.web }}</p>
      </div>
      <small>© {{ new Date().getFullYear() }} {{ empresa.nombre }}</small>
    </div>
  </v-footer>
</template>

<script setup lang="ts">
import { empresa } from '@/data/empresa'
</script>

<style scoped>
.pie-sitio { background: var(--ms-tinta); color: #fff; padding: 44px 0 28px; flex: 0 0 auto; }
.columnas { display: grid; gap: 32px; grid-template-columns: minmax(0, 1.4fr) repeat(2, minmax(0, 1fr)); }
.col { display: flex; flex-direction: column; gap: 8px; min-width: 0; overflow-wrap: anywhere; }
.col p { margin: 0; color: #c3cedd; line-height: 1.5; }
.marca strong { font-size: 1.05rem; }
h2 { font-size: .75rem; font-weight: 700; letter-spacing: .14em; text-transform: uppercase; color: var(--ms-amarillo); margin-bottom: 4px; }
a { color: #fff; text-decoration: none; padding-block: 2px; }
a:hover { color: var(--ms-amarillo); text-decoration: underline; }
a:focus-visible { outline-color: var(--ms-amarillo); }
small { grid-column: 1 / -1; padding-top: 20px; border-top: 1px solid rgba(255, 255, 255, .15); color: #aebbd0; }
@media (max-width: 720px) { .columnas { grid-template-columns: 1fr; } }
</style>
