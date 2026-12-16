import { guardarToken, salir, token } from './auth'

// En desarrollo, vite redirige /api a http://localhost:8080 (ver vite.config.mts).
// En producción define VITE_API_URL, por ejemplo https://api.tudominio.com/api
const BASE = (import.meta.env.VITE_API_URL as string | undefined) ??  '/api'     

export class ApiError extends Error {
  status: number
  constructor (status: number, mensaje: string) {
    super(mensaje)
    this.status = status
  }
}

/** Datos del formato "Orden de servicio". Lo vacío viaja como null. */
export interface OrdenNueva {
  numeroOrden: number | null
  fecha: string | null
  horaEntrada: string | null
  horaSalida: string | null
  empresa: string
  servicioRequeridoPor: string | null
  marca: string | null
  modelo: string | null
  serie: string | null
  noEquipo: string | null
  motor: string | null
  llantas: string | null
  capacidad: string | null
  horometro: string | null
  estadoEquipo: 'TRABAJANDO' | 'DETENIDO' | null
  descripcionFalla: string | null
  accionCorrectiva: string | null
  comentarios: string | null
  tecnico: string | null
  firmaTecnico: string | null
  firmante: string | null
  firma: string | null
}

export interface OrdenDetalle extends OrdenNueva {
  id: number
  numeroOrden: number
  creadoPor: string
  creadoEn: string
}

export interface OrdenResumen {
  id: number
  numeroOrden: number
  empresa: string
  fecha: string | null
  marca: string | null
  modelo: string | null
  serie: string | null
  estadoEquipo: string | null
  tecnico: string | null
  creadoEn: string
}

// publico: true = no manda el token (páginas abiertas a todos no deben fallar por una sesión vencida)
async function pedir<T> (ruta: string, init: RequestInit = {}, publico = false): Promise<T> {
  const headers = new Headers(init.headers)
  headers.set('Accept', 'application/json')
  // Con FormData el navegador pone el Content-Type (con su boundary)
  if (init.body && !(init.body instanceof FormData)) headers.set('Content-Type', 'application/json')
  if (token.value && !publico) headers.set('Authorization', `Bearer ${token.value}`)

  let r: Response
  try {
    r = await fetch(BASE + ruta, { ...init, headers })
  } catch {
    throw new ApiError(0, 'No se pudo conectar con el servidor.')
  }
  if (r.status === 401 && ruta !== '/auth/login') {
    salir()
    throw new ApiError(401, 'Tu sesión expiró. Entra de nuevo.')
  }
  if (!r.ok) {
    let mensaje = r.status === 403 ? 'No tienes permiso para hacer esto. Solo los administradores pueden.' : 'Error del servidor.'
    try { mensaje = (await r.json()).mensaje ?? mensaje } catch { /* sin cuerpo JSON */ }
    throw new ApiError(r.status, mensaje)
  }
  if (r.status === 204) return undefined as T
  return r.json() as Promise<T>
}

export async function iniciarSesion (usuario: string, clave: string) {
  const r = await pedir<{ token: string }>('/auth/login', { method: 'POST', body: JSON.stringify({ usuario, clave }) })
  guardarToken(r.token)
}

export async function registrarUsuario (d: { usuario: string, correo: string, clave: string, codigo: string }) {
  const r = await pedir<{ token: string }>('/auth/registro', { method: 'POST', body: JSON.stringify(d) })
  guardarToken(r.token)
}

export const solicitarRecuperacion = (correo: string) =>
  pedir<{ mensaje: string }>('/auth/olvide', { method: 'POST', body: JSON.stringify({ correo }) })

export const restablecerClave = (token: string, clave: string) =>
  pedir<{ mensaje: string }>('/auth/restablecer', { method: 'POST', body: JSON.stringify({ token, clave }) })

export const crearOrden = (o: OrdenNueva) => pedir<OrdenDetalle>('/ordenes', { method: 'POST', body: JSON.stringify(o) })
export const actualizarOrden = (id: number, o: OrdenNueva) =>
  pedir<OrdenDetalle>(`/ordenes/${id}`, { method: 'PUT', body: JSON.stringify(o) })

/** Baja la orden como archivo PDF (lo genera el servidor). */
export async function descargarPdfOrden (id: number, numeroOrden: number, cliente: string) {
  let r: Response
  try {
    r = await fetch(`${BASE}/ordenes/${id}/pdf`, {
      headers: { Authorization: `Bearer ${token.value ?? ''}`, Accept: 'application/pdf, application/json' },
    })
  } catch {
    throw new ApiError(0, 'No se pudo conectar con el servidor.')
  }
  if (r.status === 401) {
    salir()
    throw new ApiError(401, 'Tu sesión expiró. Entra de nuevo.')
  }
  if (!r.ok) {
    let mensaje = 'No se pudo generar el PDF.'
    try { mensaje = (await r.json()).mensaje ?? mensaje } catch { /* sin cuerpo JSON */ }
    throw new ApiError(r.status, mensaje)
  }
  const url = URL.createObjectURL(await r.blob())
  const a = document.createElement('a')
  a.href = url
  a.download = `Orden de servicio ${numeroOrden} - ${cliente}`.replace(/[\\/:*?"<>|]/g, ' ').replace(/\s+/g, ' ').trim() + '.pdf'
  document.body.appendChild(a)
  a.click()
  a.remove()
  window.setTimeout(() => URL.revokeObjectURL(url), 10000)
}
export const listarOrdenes = (q = '') => pedir<OrdenResumen[]>(`/ordenes?q=${encodeURIComponent(q)}`)
export const obtenerOrden = (id: number) => pedir<OrdenDetalle>(`/ordenes/${id}`)

// ---- Catálogo de equipos (cards con foto y características)
export interface Caracteristica { nombre: string, valor: string }

export type TipoCard = 'VENTA' | 'RENTA'

export interface CardEquipo {
  id: number
  titulo: string
  tipo: TipoCard
  datosAdicionales: string | null
  caracteristicas: Caracteristica[]
}

export const listarCatalogo = (tipo?: TipoCard) =>
  pedir<CardEquipo[]>(tipo ? `/catalogo?tipo=${tipo}` : '/catalogo', {}, true)

export function crearCard (datos: { titulo: string, tipo: TipoCard, datosAdicionales: string | null, caracteristicas: Caracteristica[] }, foto: File) {
  const f = new FormData()
  f.append('datos', new Blob([JSON.stringify(datos)], { type: 'application/json' }))
  f.append('foto', foto)
  return pedir<CardEquipo>('/catalogo', { method: 'POST', body: f })
}

export const borrarCard = (id: number) => pedir<void>(`/catalogo/${id}`, { method: 'DELETE' })

export const urlFotoCard = (id: number) => `${BASE}/catalogo/${id}/foto`
