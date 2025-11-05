CREATE TABLE orders (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Identificador único do pedido',
    client_id BIGINT DEFAULT NULL COMMENT 'Referência ao cliente que realizou o pedido',
    cpf VARCHAR(255) DEFAULT NULL COMMENT 'CPF informado no momento do pedido (caso não registrado)',
    status INT NOT NULL COMMENT 'Status atual do pedido',
    total_price DECIMAL(10, 2) NOT NULL COMMENT 'Valor total do pedido',
    created_at TIMESTAMP NOT NULL COMMENT 'Data e hora em que o pedido foi criado',
    PRIMARY KEY (id),
    CONSTRAINT fk_orders_client FOREIGN KEY (client_id) REFERENCES clients(id)
) COMMENT = 'Pedidos realizados pelos clientes';