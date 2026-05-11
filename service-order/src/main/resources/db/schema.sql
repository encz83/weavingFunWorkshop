CREATE DATABASE IF NOT EXISTS ecommerce DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE ecommerce;

CREATE TABLE IF NOT EXISTS orders (
    id            BIGINT         NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    order_no      VARCHAR(64)    NOT NULL COMMENT '订单号',
    user_id       BIGINT         NOT NULL COMMENT '用户ID',
    product_id    BIGINT         NOT NULL COMMENT '商品ID',
    product_name  VARCHAR(128)   NOT NULL COMMENT '商品名称（下单时快照）',
    quantity      INT            NOT NULL COMMENT '购买数量',
    unit_price    DECIMAL(10, 2) NOT NULL COMMENT '单价',
    total_amount  DECIMAL(12, 2) NOT NULL COMMENT '订单总金额',
    status        TINYINT        NOT NULL DEFAULT 0 COMMENT '0-待支付,1-已支付,2-已取消,3-已完成',
    created_at    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_order_no (order_no),
    KEY idx_user_id (user_id),
    KEY idx_status (status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='订单表';
