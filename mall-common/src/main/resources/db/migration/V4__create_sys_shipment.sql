CREATE TABLE sys_shipment
(
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '物流ID',
    shipment_no VARCHAR(100) NOT NULL COMMENT '物流/运单号',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    carrier VARCHAR(50) NOT NULL COMMENT '物流公司',
    status TINYINT NOT NULL DEFAULT 0 COMMENT '物流状态：0待发货，1已揽收，2运输中，3派送中，4已签收，5异常',
    origin VARCHAR(100) DEFAULT NULL COMMENT '始发地', destination VARCHAR(100) DEFAULT NULL COMMENT '目的地',
    estimated_delivery_at DATETIME DEFAULT NULL COMMENT '预计送达时间', delivered_at DATETIME DEFAULT NULL COMMENT '实际送达时间',
    created_at DATETIME NOT NULL COMMENT '创建时间', updated_at DATETIME NOT NULL COMMENT '更新时间',
    PRIMARY KEY (id), UNIQUE KEY uk_shipment_no (shipment_no), KEY idx_order_id (order_id),
    KEY idx_status (status), KEY idx_created_at (created_at),
    CONSTRAINT fk_shipment_order FOREIGN KEY (order_id) REFERENCES sys_order (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统物流/运单表';
