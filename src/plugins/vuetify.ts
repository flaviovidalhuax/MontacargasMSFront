/**
 * plugins/vuetify.ts
 *
 * Framework documentation: https://vuetifyjs.com`
 */

// Composables
import { createVuetify } from 'vuetify'
// Styles
import '@mdi/font/css/materialdesignicons.css'
import 'vuetify/styles'

// https://vuetifyjs.com/en/introduction/why-vuetify/#feature-guides
export default createVuetify({
  theme: {
    defaultTheme: 'system',
    themes: {
      light: { colors: { primary: '#0050B8', secondary: '#FFD100', background: '#F4F7FB', surface: '#FFFFFF' } },
      dark: { colors: { primary: '#2F7BE0', secondary: '#FFD100', background: '#0B1523', surface: '#162234' } },
    },
  },
})
