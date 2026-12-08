CREATE TABLE usuario (
  id         BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre     VARCHAR(60)  NOT NULL UNIQUE,
  clave_hash VARCHAR(100) NOT NULL,
  creado_en  DATETIME(6)  NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE orden_servicio (
  id             BIGINT AUTO_INCREMENT PRIMARY KEY,
  numero_cliente VARCHAR(40),
  empresa        VARCHAR(150) NOT NULL,
  accion         VARCHAR(40)  NOT NULL,
  actividades    TEXT,
  costo          DECIMAL(12,2),
  firmante       VARCHAR(150) NOT NULL,
  firma          MEDIUMTEXT   NOT NULL,
  creado_por     VARCHAR(60)  NOT NULL,
  creado_en      DATETIME(6)  NOT NULL,
  INDEX idx_orden_creado (creado_en),
  INDEX idx_orden_cliente (numero_cliente)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE orden_material (
  orden_id BIGINT       NOT NULL,
  nombre   VARCHAR(150) NOT NULL,
  cantidad DECIMAL(10,2),
  CONSTRAINT fk_material_orden FOREIGN KEY (orden_id) REFERENCES orden_servicio (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
