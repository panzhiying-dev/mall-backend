package com.zhyp.mall.order.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.zhyp.mall.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_order")
public class Order extends BaseEntity {
    private String orderNo;
    private Long userId;
    private Integer status;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private String remark;
}
