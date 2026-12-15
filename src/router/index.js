import { createRouter, createWebHistory } from 'vue-router'

import Home from '../views/Home.vue'
import Mantenimiento from '../views/Mantenimiento.vue'
import Venta from '../views/Venta.vue'
import Renta from '../views/Renta.vue'
import Galery from '../views/Galery.vue'
import Contac from '../views/Contac.vue'
import Login from '../views/Login.vue'
import Orden from '../views/Orden.vue'
import Ordenes from '../views/Ordenes.vue'
import Catalogo from '../views/Catalogo.vue'
import Registro from '../views/Registro.vue'
import Recuperar from '../views/Recuperar.vue'
import Restablecer from '../views/Restablecer.vue'
import { esAdmin, sesion } from '../data/auth'

const routes = [
  { path: '/', name: 'Home', component: Home },
  { path: '/mantenimiento', name: 'Mantenimiento', component: Mantenimiento },
  { path: '/venta', name: 'Venta', component: Venta },
  { path: '/renta', name: 'Renta', component: Renta },
  { path: '/galeria', alias: '/Galery', name: 'Galery', component: Galery },
  { path: '/contacto', alias: ['/Cont', '/ServiceOport'], name: 'Contact', component: Contac },
  { path: '/acceso', name: 'Login', component: Login },
  { path: '/registro', name: 'Registro', component: Registro },
  { path: '/recuperar', name: 'Recuperar', component: Recuperar },
  { path: '/restablecer', name: 'Restablecer', component: Restablecer },
  { path: '/orden', name: 'Orden', component: Orden, meta: { privada: true } },
  { path: '/catalogo', name: 'Catalogo', component: Catalogo, meta: { privada: true, admin: true } },
  { path: '/ordenes', name: 'Ordenes', component: Ordenes, meta: { privada: true } },
  { path: '/servicio1', redirect: '/mantenimiento' },
  { path: '/servicio2', redirect: '/mantenimiento' },
  { path: '/servicio3', redirect: '/mantenimiento' },
  { path: '/:resto(.*)*', redirect: '/' }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior: () => ({ top: 0 })
})

router.beforeEach(to => {
  if (sesion.value && (to.name === 'Login' || to.name === 'Registro')) return '/orden'
  if (to.meta.privada && !sesion.value) return { path: '/acceso', query: { destino: to.fullPath } }
  if (to.meta.admin && !esAdmin.value) return '/orden'
})

export default router
