-- =====================================================
-- DDL para crear el esquema completo de UNIR Supplies Catalogue
-- =====================================================

-- Creacion de schema
CREATE SCHEMA supplies_orders;
USE supplies_orders;

-- Tabla principal de órdenes
CREATE TABLE orders (
                        id INTEGER NOT NULL AUTO_INCREMENT,
                        name VARCHAR(255) NOT NULL,
                        order_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        total DECIMAL(10,2) NOT NULL,
                        comment TEXT,
                        status ENUM('EN_PROCESO', 'CANCELADO', 'ENTREGADO') NOT NULL DEFAULT 'EN_PROCESO',
                        owner_id INTEGER NOT NULL,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                        PRIMARY KEY (id)
);

-- Tabla de ítems de órdenes
CREATE TABLE order_item (
                            id INTEGER NOT NULL AUTO_INCREMENT,
                            order_id INTEGER NOT NULL,
                            id_catalogue INTEGER NOT NULL,
                            quantity INTEGER NOT NULL CHECK (quantity >= 0),
                            sub_total DECIMAL(10,2) NOT NULL,
                            PRIMARY KEY (id),
                            CONSTRAINT fk_order_item_order_id
                                FOREIGN KEY (order_id) REFERENCES orders(id)
                                    ON DELETE CASCADE ON UPDATE CASCADE
);
