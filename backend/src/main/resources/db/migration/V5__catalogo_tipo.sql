-- Las cards del catálogo pueden ser de venta o de renta (las existentes quedan como venta)
ALTER TABLE catalogo_equipo
  ADD COLUMN tipo VARCHAR(10) NOT NULL DEFAULT 'VENTA' AFTER titulo,
  ADD INDEX idx_catalogo_tipo (tipo);
