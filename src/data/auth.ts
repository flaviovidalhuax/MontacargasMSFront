import { computed, ref } from 'vue'

/** El token (JWT) lo entrega la API al iniciar sesión. Se guarda solo mientras dure la pestaña. */
const KEY = 'ms-token'

function leer (): string | null {
  try { return sessionStorage.getItem(KEY) } catch { return null }
}

export const token = ref<string | null>(leer())
export const sesion = computed(() => token.value !== null)

/** Rol que trae el token. Solo sirve para mostrar u ocultar opciones; el servidor es quien lo exige. */
function rolDelToken (t: string | null): string | null {
  if (!t) return null
  try {
    const p = t.split('.')[1].replace(/-/g, '+').replace(/_/g, '/')
    const json = JSON.parse(atob(p.padEnd(Math.ceil(p.length / 4) * 4, '=')))
    return typeof json.rol === 'string' ? json.rol : null
  } catch {
    return null
  }
}
export const esAdmin = computed(() => rolDelToken(token.value) === 'ADMIN')

export function guardarToken (valor: string) {
  token.value = valor
  try { sessionStorage.setItem(KEY, valor) } catch { /* sin almacenamiento */ }
}

export function salir () {
  token.value = null
  try { sessionStorage.removeItem(KEY) } catch { /* sin almacenamiento */ }
}
