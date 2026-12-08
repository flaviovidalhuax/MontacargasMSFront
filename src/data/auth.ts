import { ref } from 'vue'

/**
 * Acceso básico. Usuario y clave se leen de un archivo .env (ver .env.example).
 * AVISO: en un sitio sin servidor, esta clave viaja dentro del código que
 * descarga el navegador, así que solo frena a visitantes casuales.
 * Para proteger datos de clientes se necesita un servidor con autenticación real.
 */
const usuarioValido = import.meta.env.VITE_USUARIO as string | undefined
const claveValida = import.meta.env.VITE_CLAVE as string | undefined

const KEY = 'ms-sesion'
function leer (): boolean {
  try { return sessionStorage.getItem(KEY) === '1' } catch { return false }
}

export const sesion = ref(leer())
export const configurado = Boolean(usuarioValido && claveValida)

export function entrar (usuario: string, clave: string): boolean {
  if (!configurado || usuario !== usuarioValido || clave !== claveValida) return false
  sesion.value = true
  try { sessionStorage.setItem(KEY, '1') } catch { /* sin almacenamiento */ }
  return true
}

export function salir () {
  sesion.value = false
  try { sessionStorage.removeItem(KEY) } catch { /* sin almacenamiento */ }
}
