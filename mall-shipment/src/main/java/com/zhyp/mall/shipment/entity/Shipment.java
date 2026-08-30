package com.zhyp.mall.shipment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.zhyp.mall.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

@Data @EqualsAndHashCode(callSuper = true) @TableName("sys_shipment")
public class Shipment extends BaseEntity {
    private String shipmentNo;
    private Long orderId;
    private String carrier;
    private Integer status;
    private String origin;
    private String destination;
    private LocalDateTime estimatedDeliveryAt;
    private LocalDateTime deliveredAt;
}
