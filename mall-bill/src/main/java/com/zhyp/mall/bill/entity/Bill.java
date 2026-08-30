package com.zhyp.mall.bill.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.zhyp.mall.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @EqualsAndHashCode(callSuper = true) @TableName("sys_bill")
public class Bill extends BaseEntity {
    private String billNo;
    private Long userId;
    private Long orderId;
    private BigDecimal amount;
    private String currency;
    private Integer type;
    private Integer status;
    private String description;
    private LocalDateTime paidAt;
}
