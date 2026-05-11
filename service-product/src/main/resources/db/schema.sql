CREATE DATABASE IF NOT EXISTS ecommerce DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE ecommerce;

CREATE TABLE IF NOT EXISTS products (
    id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '商品ID',
    name         VARCHAR(128) NOT NULL COMMENT '商品名称',
    description  VARCHAR(512)          DEFAULT NULL COMMENT '商品描述',
    price        DECIMAL(10, 2) NOT NULL COMMENT '价格',
    stock        INT          NOT NULL DEFAULT 0 COMMENT '库存',
    status       TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：1-上架，0-下架',
    created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_name (name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='商品表';
