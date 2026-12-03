import { createRouter, createWebHistory } from 'vue-router'

import Home from '../views/Home.vue'
import Mantenimiento from '../views/Mantenimiento.vue'
import Venta from '../views/Venta.vue'
import Galery from '../views/Galery.vue'
import Contac from '../views/Contac.vue'

const routes = [
  { path: '/', name: 'Home', component: Home },
  { path: '/mantenimiento', name: 'Mantenimiento', component: Mantenimiento },
  { path: '/venta', name: 'Venta', component: Venta },
  { path: '/galeria', alias: '/Galery', name: 'Galery', component: Galery },
  { path: '/contacto', alias: ['/Cont', '/ServiceOport'], name: 'Contact', component: Contac },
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

export default router
