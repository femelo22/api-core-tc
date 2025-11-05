CREATE TABLE order_items (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Identificador do item do pedido',
    order_id BIGINT NOT NULL COMMENT 'Referência ao pedido',
    product_id BIGINT NOT NULL COMMENT 'Referência ao produto',
    amount INT COMMENT 'Quantidade do produto no pedido',
    unit_price DECIMAL(10, 2) COMMENT 'Preço unitário do produto no momento do pedido',
    notes VARCHAR(250) COMMENT 'Observações adicionais sobre o item',
    PRIMARY KEY (id),
    CONSTRAINT fk_order_items_order FOREIGN KEY (order_id) REFERENCES orders(id),
    CONSTRAINT fk_order_items_product FOREIGN KEY (product_id) REFERENCES products(id)
) COMMENT = 'Itens associados a um pedido';