package com.zhyp.mall.shipment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data public class ShipmentCreateDTO {
    @NotBlank(message = "运单号不能为空") private String shipmentNo;
    @NotNull(message = "订单ID不能为空") private Long orderId;
    @NotBlank(message = "物流公司不能为空") private String carrier;
    private String origin;
    private String destination;
    private LocalDateTime estimatedDeliveryAt;
}
