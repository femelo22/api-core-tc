CREATE TABLE payments (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Identificador único do pagamento',
    order_id BIGINT NOT NULL COMMENT 'Referência ao pedido',
    type ENUM('PIX', 'CASH', 'CREDIT_CARD', 'DEBIT_CARD') NOT NULL COMMENT 'Tipo do pagamento',
    status ENUM('CREATED','IN_PROGRESS', 'PAID', 'CANCELLED') NOT NULL COMMENT 'Status atual do pagamento',
    qr_code VARCHAR(255) COMMENT 'QRcode para pagamento',
    PRIMARY KEY (id),
    CONSTRAINT fk_payments_order FOREIGN KEY (order_id) REFERENCES orders(id)
) COMMENT = 'Pagamentos associados a um pedido';