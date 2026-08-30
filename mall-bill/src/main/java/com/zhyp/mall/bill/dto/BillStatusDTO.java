package com.zhyp.mall.bill.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BillStatusDTO {
    @NotNull(message = "账单状态不能为空")
    private Integer status;
}
