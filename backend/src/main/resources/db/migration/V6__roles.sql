-- Roles: ADMIN (administra el catálogo de venta y renta) y USUARIO (solo órdenes de servicio).
ALTER TABLE usuario ADD COLUMN rol VARCHAR(10) NOT NULL DEFAULT 'USUARIO';

-- El usuario más antiguo (el que se creó primero) pasa a ser administrador.
UPDATE usuario SET rol = 'ADMIN' WHERE id = (SELECT primero FROM (SELECT MIN(id) AS primero FROM usuario) t);
