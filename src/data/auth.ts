import { computed, ref } from 'vue'

/** El token (JWT) lo entrega la API al iniciar sesión. Se guarda solo mientras dure la pestaña. */
const KEY = 'ms-token'

function leer (): string | null {
  try { return sessionStorage.getItem(KEY) } catch { return null }
}

export const token = ref<string | null>(leer())
export const sesion = computed(() => token.value !== null)

export function guardarToken (valor: string) {
  token.value = valor
  try { sessionStorage.setItem(KEY, valor) } catch { /* sin almacenamiento */ }
}

export function salir () {
  token.value = null
  try { sessionStorage.removeItem(KEY) } catch { /* sin almacenamiento */ }
}
