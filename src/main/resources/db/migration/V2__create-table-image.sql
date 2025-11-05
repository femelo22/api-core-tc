CREATE TABLE images (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Identificador da imagem',
    key_image VARCHAR(100) COMMENT 'Chave única da imagem (pode ser usada para controle interno)',
    link_image VARCHAR(200) COMMENT 'URL da imagem do produto',
    id_product BIGINT COMMENT 'Referência ao produto relacionado',
    PRIMARY KEY (id),
    CONSTRAINT fk_images_product FOREIGN KEY (id_product) REFERENCES products(id)
) COMMENT = 'Imagens vinculadas aos produtos';