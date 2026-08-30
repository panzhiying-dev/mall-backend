package com.zhyp.mall.shipment.dto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data public class ShipmentStatusDTO { @NotNull(message = "物流状态不能为空") private Integer status; }
