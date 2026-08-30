package com.zhyp.mall.shipment.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data @TableName("sys_shipment_tracking")
public class ShipmentTracking {
    @TableId(value = "id", type = IdType.AUTO) private Long id;
    private Long shipmentId;
    private Integer status;
    private String location;
    private String description;
    private LocalDateTime occurredAt;
    @TableField(fill = com.baomidou.mybatisplus.annotation.FieldFill.INSERT) private LocalDateTime createdAt;
}
