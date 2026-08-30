package com.zhyp.mall.shipment.dto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;
@Data public class TrackingCreateDTO {
    @NotNull(message = "物流状态不能为空") private Integer status;
    private String location;
    private String description;
    @NotNull(message = "事件时间不能为空") private LocalDateTime occurredAt;
}
