CREATE TABLE clients (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Identificador único do cliente',
    cpf VARCHAR(11) DEFAULT NULL COMMENT 'CPF do cliente (formato apenas números)',
    email VARCHAR(155) NOT NULL COMMENT 'Endereço de e-mail do cliente',
    name VARCHAR(155) NOT NULL COMMENT 'Nome completo do cliente',
    phone VARCHAR(55) DEFAULT NULL COMMENT 'Telefone de contato do cliente',
    created_at DATETIME(6) DEFAULT NULL COMMENT 'Data e hora de criação do registro',
    updated_at DATETIME(6) DEFAULT NULL COMMENT 'Data e hora da última atualização',
    PRIMARY KEY (id),
    UNIQUE KEY (email),
    UNIQUE KEY (cpf)
) COMMENT = 'Tabela de clientes cadastrados no sistema';