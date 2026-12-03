/**
 * Datos de la empresa en un solo lugar.
 * IMPORTANTE: confirma cada dato antes de publicar.
 */
export const empresa = {
  nombre: 'Multiservicios Montacargas MS',
  razonSocial: 'Multiservicios Montacargas, S.A. de C.V.',
  // Número de WhatsApp con lada de país, solo dígitos. Ejemplo de formato: 52 + 10 dígitos.
  // Si se deja vacío, WhatsApp pide elegir el contacto.
  whatsapp: '',
  telefono: '', // 10 dígitos
  correo: '',
  direccion: '', // calle, número, colonia, ciudad, C.P.
}

export function enlaceWhatsApp (mensaje: string): string {
  return `https://wa.me/${empresa.whatsapp}?text=${encodeURIComponent(mensaje)}`
}
