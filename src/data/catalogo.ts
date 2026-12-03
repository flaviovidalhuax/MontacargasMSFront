export const servicios = [
  {
    id: 'preventivo',
    titulo: 'Mantenimiento preventivo',
    icono: 'mdi-calendar-check',
    texto: 'Revisiones programadas para detectar desgaste antes de que detenga tu operación.',
    puntos: ['Cambio de aceite y filtros', 'Revisión de frenos y dirección', 'Lubricación de mástil y cadenas', 'Reporte del estado del equipo'],
  },
  {
    id: 'correctivo',
    titulo: 'Mantenimiento correctivo',
    icono: 'mdi-wrench',
    texto: 'Diagnóstico y reparación cuando el equipo falla.',
    puntos: ['Motor y transmisión', 'Sistema hidráulico y fugas', 'Sistema eléctrico y baterías', 'Cambio de llantas y refacciones'],
  },
  {
    id: 'asesoria',
    titulo: 'Asesoría personalizada',
    icono: 'mdi-account-hard-hat',
    texto: 'Te ayudamos a decidir si conviene reparar, renovar o comprar.',
    puntos: ['Selección por capacidad y altura', 'Revisión de equipos usados', 'Plan de mantenimiento para tu flota', 'Recomendaciones de uso seguro'],
  },
]

export const proceso = [
  { titulo: 'Solicitas', texto: 'Nos cuentas marca, modelo y la falla o servicio que necesitas.' },
  { titulo: 'Diagnosticamos', texto: 'Un técnico revisa el equipo.' },
  { titulo: 'Cotizamos', texto: 'Recibes el detalle de trabajo y refacciones para autorizar.' },
  { titulo: 'Entregamos', texto: 'Probamos el equipo y te explicamos lo realizado.' },
]

// Categorías de ejemplo: reemplázalas por tu inventario real.
export const equipos = [
  { nombre: 'Montacargas de combustión (gas LP)', tipo: 'Combustión', condicion: 'Nuevo o seminuevo', uso: 'Patios, andenes y trabajo continuo.' },
  { nombre: 'Montacargas eléctrico', tipo: 'Eléctrico', condicion: 'Nuevo o seminuevo', uso: 'Almacenes cerrados, sin emisiones en el punto de uso.' },
  { nombre: 'Patín y apilador eléctrico', tipo: 'Eléctrico', condicion: 'Nuevo o seminuevo', uso: 'Pasillos reducidos y cargas ligeras.' },
  { nombre: 'Montacargas diésel', tipo: 'Combustión', condicion: 'Seminuevo', uso: 'Exteriores y cargas pesadas.' },
]

export const marcas = ['Caterpillar', 'Doosan', 'Nissan', 'Hyundai', 'Toyota']
