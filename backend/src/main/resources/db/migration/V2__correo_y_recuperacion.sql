ALTER TABLE usuario ADD COLUMN correo VARCHAR(150) NULL UNIQUE AFTER nombre;

CREATE TABLE token_recuperacion (
  id         BIGINT AUTO_INCREMENT PRIMARY KEY,
  usuario_id BIGINT      NOT NULL,
  token_hash CHAR(64)    NOT NULL UNIQUE,
  expira_en  DATETIME(6) NOT NULL,
  creado_en  DATETIME(6) NOT NULL,
  CONSTRAINT fk_token_usuario FOREIGN KEY (usuario_id) REFERENCES usuario (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
