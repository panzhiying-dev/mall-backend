package com.zhyp.mall.bill.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data

public class BillCreateDTO {

    private Long orderId;

    @NotNull(message = "账单金额不能为空")

    @DecimalMin(value = "0.01", message = "账单金额必须大于0")

    private BigDecimal amount;

    @NotNull(message = "账单类型不能为空")

    private Integer type;

    private String currency = "CNY";

    private String description;

}
