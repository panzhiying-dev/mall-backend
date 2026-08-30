CREATE TABLE sys_order
(
    id           BIGINT         NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    order_no     VARCHAR(50)    NOT NULL COMMENT '订单编号',
    user_id      BIGINT         NOT NULL COMMENT '用户ID',
    status       TINYINT        NOT NULL DEFAULT 0 COMMENT '订单状态：0待支付，1已支付，2已发货，3已完成，4已取消，5退款中，6已退款',
    total_amount DECIMAL(12, 2) NOT NULL DEFAULT 0.00 COMMENT '订单总金额',
    paid_amount  DECIMAL(12, 2) NOT NULL DEFAULT 0.00 COMMENT '实付金额',
    remark       VARCHAR(500) DEFAULT NULL COMMENT '订单备注',
    created_at   DATETIME       NOT NULL COMMENT '创建时间',
    updated_at   DATETIME       NOT NULL COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_order_no (order_no),
    KEY idx_user_id (user_id),
    KEY idx_status (status),
    KEY idx_created_at (created_at),
    CONSTRAINT fk_order_user FOREIGN KEY (user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统订单表';
