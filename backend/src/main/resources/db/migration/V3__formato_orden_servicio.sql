-- Campos del formato en papel "Orden de servicio"
ALTER TABLE orden_servicio
  ADD COLUMN numero_orden INT NULL AFTER id,
  ADD COLUMN fecha DATE NULL,
  ADD COLUMN hora_entrada TIME NULL,
  ADD COLUMN hora_salida TIME NULL,
  ADD COLUMN servicio_requerido_por VARCHAR(150) NULL,
  ADD COLUMN marca VARCHAR(80) NULL,
  ADD COLUMN modelo VARCHAR(80) NULL,
  ADD COLUMN serie VARCHAR(80) NULL,
  ADD COLUMN no_equipo VARCHAR(80) NULL,
  ADD COLUMN motor VARCHAR(80) NULL,
  ADD COLUMN llantas VARCHAR(80) NULL,
  ADD COLUMN capacidad VARCHAR(40) NULL,
  ADD COLUMN horometro VARCHAR(40) NULL,
  ADD COLUMN estado_equipo VARCHAR(12) NULL,
  ADD COLUMN descripcion_falla TEXT NULL,
  ADD COLUMN accion_correctiva TEXT NULL,
  ADD COLUMN comentarios TEXT NULL,
  ADD COLUMN tecnico VARCHAR(150) NULL,
  ADD COLUMN firma_tecnico MEDIUMTEXT NULL,
  MODIFY accion VARCHAR(40) NULL,
  MODIFY firmante VARCHAR(150) NULL,
  MODIFY firma MEDIUMTEXT NULL;

-- Órdenes que ya existieran: su número de orden pasa a ser su id
UPDATE orden_servicio SET numero_orden = id, descripcion_falla = actividades WHERE numero_orden IS NULL;

ALTER TABLE orden_servicio
  MODIFY numero_orden INT NOT NULL,
  ADD UNIQUE KEY uk_orden_numero (numero_orden);
