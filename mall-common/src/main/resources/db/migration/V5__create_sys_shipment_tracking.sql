CREATE TABLE sys_shipment_tracking
(
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '物流轨迹ID', shipment_id BIGINT NOT NULL COMMENT '物流/运单ID',
    status TINYINT NOT NULL COMMENT '物流状态：1已揽收，2运输中，3到达分拨中心，4派送中，5已签收，6异常',
    location VARCHAR(200) DEFAULT NULL COMMENT '当前位置', description VARCHAR(500) DEFAULT NULL COMMENT '物流描述',
    occurred_at DATETIME NOT NULL COMMENT '物流事件发生时间', created_at DATETIME NOT NULL COMMENT '创建时间',
    PRIMARY KEY (id), KEY idx_shipment_id (shipment_id), KEY idx_occurred_at (occurred_at),
    CONSTRAINT fk_tracking_shipment FOREIGN KEY (shipment_id) REFERENCES sys_shipment (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='物流轨迹表';
