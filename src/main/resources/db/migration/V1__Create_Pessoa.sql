CREATE TABLE pessoa (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL ,
    ativo BOOLEAN NOT NULL DEFAULT FALSE,
    logradouro VARCHAR(255) NULL,
    numero VARCHAR(10) NULL,
    complemento VARCHAR(255) NULL,
    bairro VARCHAR(50) NULL,
    cep VARCHAR(25) NULL,
    cidade VARCHAR(50) NULL,
    estado VARCHAR(3) NULL
);