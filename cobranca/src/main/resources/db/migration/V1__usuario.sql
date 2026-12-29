CREATE TABLE usuario (
  id         BIGINT       NOT NULL AUTO_INCREMENT,
  email      VARCHAR(254) NOT NULL,
  senha_hash VARCHAR(100) NOT NULL,
  papel      VARCHAR(20)  NOT NULL,
  criado_em  DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (id),
  CONSTRAINT uk_usuario_email UNIQUE (email),
  CONSTRAINT ck_usuario_papel CHECK (papel IN ('MOTORISTA', 'ANALISTA', 'PARCEIRO'))
);
