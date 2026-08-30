CREATE TABLE sys_bill
(
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '账单ID',
    bill_no VARCHAR(50) NOT NULL COMMENT '账单编号',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    order_id BIGINT DEFAULT NULL COMMENT '订单ID',
    amount DECIMAL(12, 2) NOT NULL DEFAULT 0.00 COMMENT '账单金额',
    currency VARCHAR(10) NOT NULL DEFAULT 'CNY' COMMENT '货币',
    type TINYINT NOT NULL COMMENT '账单类型：1订单支付，2退款，3充值，4其他',
    status TINYINT NOT NULL DEFAULT 0 COMMENT '账单状态：0待支付，1已支付，2已取消，3已退款',
    description VARCHAR(500) DEFAULT NULL COMMENT '账单描述',
    paid_at DATETIME DEFAULT NULL COMMENT '支付时间',
    created_at DATETIME NOT NULL COMMENT '创建时间',
    updated_at DATETIME NOT NULL COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_bill_no (bill_no), KEY idx_user_id (user_id), KEY idx_order_id (order_id),
    KEY idx_status (status), KEY idx_created_at (created_at),
    CONSTRAINT fk_bill_user FOREIGN KEY (user_id) REFERENCES sys_user (id),
    CONSTRAINT fk_bill_order FOREIGN KEY (order_id) REFERENCES sys_order (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统账单表';
