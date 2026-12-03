<template>
  <v-app>

    <v-app-bar color="primary" density="compact" rounded :elevation="4">
        <v-app-bar-title> Multiservicios Montacargas MS</v-app-bar-title>

        <v-menu>
              <template v-slot:activator="{ props }">
                  <v-btn
                  color="red darken-1"
                  v-bind="props"
                  >
                  Inicio
                  </v-btn>
              </template>
              <v-list>
                  <v-list-item
                  v-for="(item, index) in callUs"
                  :key="index"
                  :to="item.to"
                  :value="index"
                  >
                    <v-list-item-title>{{ item.title }}</v-list-item-title>
                  </v-list-item>
              </v-list>
        </v-menu>
        <v-menu>
              <template v-slot:activator="{ props }">
                  <v-btn
                  color="red darken-1"
                  v-bind="props"
                  >
                  Servicios
                  </v-btn>
              </template>
              <v-list>
                  <v-list-item
                  v-for="(item, index) in services"
                  :key="index"
                  :to="item.to"
                  :value="index"
                  >
                    <v-list-item-title>{{ item.title }}</v-list-item-title>
                  </v-list-item>
              </v-list>
        </v-menu>
        <v-menu>
              <template v-slot:activator="{ props }">
                  <v-btn
                  color="red darken-1"
                  v-bind="props"
                  >
                  Montacargas
                  </v-btn>
              </template>
              <v-list>
                  <v-list-item
                  v-for="(item, index) in marca"
                  :key="index"
                  :to="item.to"
                  :value="index"
                  >
                    <v-list-item-title>{{ item.title }}</v-list-item-title>
                  </v-list-item>
              </v-list>
        </v-menu>
3

    </v-app-bar>


    <v-main>
      <div class="logo-wrapper" style="width: 100%; height: 700px;">
        <LogoMS width="30%"  height="auto" :class="{ 'logo-slide': animate }"/>
                  <MontacargasPartes width="800px" height="50px" />

      </div>
          
          <v-container fluid>
            <router-view></router-view>
          </v-container>
    </v-main>
    <v-btn
      class="btn-theme  btn-theme"
      icon="mdi-theme-light-dark"
      location="bottom right"
      @click="$vuetify.theme.cycle()"
    />
  </v-app>

  <Footer />
</template>

<script lang="ts" setup>
// @ts-ignore Icono.vue is a Vue SFC without a local TypeScript declaration.
import Icono from './components/Icono.vue';
// @ts-ignore Footer.vue is a Vue SFC without a local TypeScript declaration.
import Footer from './components/Footer.vue';
// @ts-ignore LogoMS.vue is a Vue SFC without a local TypeScript declaration.
import LogoMS from './components/LogoMs.vue'
import { ref, onMounted, onUnmounted } from 'vue'
// @ts-ignore MontacargasPartes.vue is a Vue SFC without a local TypeScript declaration.
import MontacargasPartes from './components/MontacargasPartes.vue';


const animate = ref(false)
let interval:any

onMounted(() => {
  const run = () => {
    animate.value = false
    requestAnimationFrame(() => {
      requestAnimationFrame(() => {
        animate.value = true
      })
    })
  }

  run() 
  interval = setInterval(run, 5000) 
})

onUnmounted(() => clearInterval(interval));

const  services =[
        { title: 'Mantenimiento preventivo', icon: 'mdi-cog', to: '/servicio1'  },
        { title: 'Mantenimiento correctivo', icon: 'mdi-cloud', to: '/servicio2'  },
        { title: 'Asesoria personalizada', icon: 'mdi-account', to: '/servicio3'  }
      ]
const callUs = [
        { title: 'Home', icon: 'mdi-cog', to: '/' },
        { title: 'Contacto', icon: 'mdi-cog', to: '/Cont' },
        { title: 'galery', icon: 'mdi-cloud', to: '/Galery' },
        { title: 'Servicio Oportunity', icon: 'mdi-account', to: '/ServiceOport' },
      ]
const  marca =[
        { title: 'Caterpillar', icon: 'mdi-cog', to: '/servicio1'  },
        { title: 'Dossan', icon: 'mdi-cloud', to: '/servicio2'  },
        { title: 'Nissan', icon: 'mdi-account', to: '/servicio3'  },
        { title: 'Hyundai', icon: 'mdi-account', to: '/servicio4'  }
      ]
      
</script>
<style scoped>
.btn-theme {
  position: absolute;
  top: 100;
  right: 100;
  z-index: 1000;
}
.logo-wrapper {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 400px;
  padding: 120px; 
  overflow: hidden; /* evita scroll horizontal durante la animación */
}

.logo-slide {
  animation: slideInFromLeft 2s ease-out forwards;
}

@keyframes slideInFromLeft {
  from {
    transform: translateX(-100vw);
    opacity: 0;
  }
  to {
    transform: translateX(0);
    opacity: 1;
  }
}
</style>
