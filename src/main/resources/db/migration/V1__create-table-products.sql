CREATE TABLE products (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Identificador único do produto',
    name VARCHAR(155) NOT NULL COMMENT 'Nome do produto',
    category ENUM('DESSERT', 'DRINK', 'MAIN_COURSE', 'SIDE') NOT NULL COMMENT 'Categoria do produto',
    description VARCHAR(255) NOT NULL COMMENT 'Descrição detalhada do produto',
    price DOUBLE NOT NULL COMMENT 'Preço do produto',
    link_image VARCHAR(255) COMMENT 'URL da imagem ilustrativa do produto',
    active TINYINT COMMENT 'Indica se o produto está ativo (1) ou inativo (0)',
    created_at DATETIME(6) DEFAULT NULL COMMENT 'Data de criação do produto',
    updated_at DATETIME(6) DEFAULT NULL COMMENT 'Data da última atualização do produto',
    PRIMARY KEY (id)
) COMMENT = 'Catálogo de produtos disponíveis';