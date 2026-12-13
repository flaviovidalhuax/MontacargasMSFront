-- Cards del catálogo de montacargas (con características y foto)
CREATE TABLE catalogo_equipo (
  id                BIGINT AUTO_INCREMENT PRIMARY KEY,
  titulo            VARCHAR(120) NOT NULL,
  datos_adicionales TEXT NULL,
  creado_por        VARCHAR(60)  NOT NULL,
  creado_en         DATETIME(6)  NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE catalogo_caracteristica (
  equipo_id BIGINT       NOT NULL,
  posicion  INT          NOT NULL,
  nombre    VARCHAR(80)  NOT NULL,
  valor     VARCHAR(500) NOT NULL,
  PRIMARY KEY (equipo_id, posicion),
  CONSTRAINT fk_carac_equipo FOREIGN KEY (equipo_id) REFERENCES catalogo_equipo (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE catalogo_foto (
  equipo_id BIGINT      PRIMARY KEY,
  tipo      VARCHAR(20) NOT NULL,
  datos     MEDIUMBLOB  NOT NULL,
  CONSTRAINT fk_foto_equipo FOREIGN KEY (equipo_id) REFERENCES catalogo_equipo (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
