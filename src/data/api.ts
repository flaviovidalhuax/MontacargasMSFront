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

export interface Material { nombre: string, cantidad: number | null }

export interface OrdenNueva {
  numeroCliente: string
  empresa: string
  accion: string
  actividades: string
  costo: number | null
  materiales: Material[]
  firmante: string
  firma: string
}

export interface OrdenDetalle extends OrdenNueva {
  id: number
  creadoPor: string
  creadoEn: string
}

export interface OrdenResumen {
  id: number
  numeroCliente: string | null
  empresa: string
  accion: string
  costo: number | null
  creadoPor: string
  creadoEn: string
}

async function pedir<T> (ruta: string, init: RequestInit = {}): Promise<T> {
  const headers = new Headers(init.headers)
  headers.set('Accept', 'application/json')
  if (init.body) headers.set('Content-Type', 'application/json')
  if (token.value) headers.set('Authorization', `Bearer ${token.value}`)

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
    let mensaje = 'Error del servidor.'
    try { mensaje = (await r.json()).mensaje ?? mensaje } catch { /* sin cuerpo JSON */ }
    throw new ApiError(r.status, mensaje)
  }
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
export const listarOrdenes = () => pedir<OrdenResumen[]>('/ordenes')
export const obtenerOrden = (id: number) => pedir<OrdenDetalle>(`/ordenes/${id}`)
