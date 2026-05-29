ALTER TABLE lancamento add id_pessoa BIGINT NOT NULL;
ALTER TABLE lancamento add id_categoria BIGINT NOT NULL;
ALTER TABLE lancamento add FOREIGN KEY (id_pessoa) REFERENCES pessoa(id);
ALTER TABLE lancamento add FOREIGN KEY (id_categoria) REFERENCES categoria(id);

