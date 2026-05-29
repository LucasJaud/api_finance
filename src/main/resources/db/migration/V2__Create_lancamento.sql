CREATE TABLE lancamento (
    id BIGSERIAL PRIMARY KEY,
    descricao VARCHAR(255),
    data_vencimento DATE NOT NULL,
    data_pagamento DATE NULL,
    valor NUMERIC(14,4) NOT NULL,
    observacao VARCHAR(500),
    tipo Varchar(50) NOT NULL
);