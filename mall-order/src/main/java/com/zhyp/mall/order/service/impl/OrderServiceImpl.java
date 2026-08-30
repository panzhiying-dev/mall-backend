package com.zhyp.mall.order.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhyp.mall.common.exception.BusinessException;
import com.zhyp.mall.order.dto.OrderCreateDTO;
import com.zhyp.mall.order.entity.Order;
import com.zhyp.mall.order.mapper.OrderMapper;
import com.zhyp.mall.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
    private static final int MIN_STATUS = 0;
    private static final int MAX_STATUS = 6;

    @Override
    public Order create(Long userId, OrderCreateDTO dto) {
        Order order = new Order();
        BeanUtils.copyProperties(dto, order);
        order.setOrderNo("O" + UUID.randomUUID().toString().replace("-", "").substring(0, 32));
        order.setUserId(userId);
        order.setStatus(0);
        order.setPaidAmount(BigDecimal.ZERO);
        save(order);
        return order;
    }

    @Override
    public Order getOwned(Long userId, Long id) {
        Order order = lambdaQuery().eq(Order::getId, id).eq(Order::getUserId, userId).one();
        if (order == null) throw new BusinessException("订单不存在");
        return order;
    }

    @Override
    public boolean updateStatus(Long userId, Long id, Integer status) {
        if (status < MIN_STATUS || status > MAX_STATUS) throw new BusinessException("订单状态不合法");
        Order order = getOwned(userId, id);
        order.setStatus(status);
        if (status == 1 && order.getPaidAmount().compareTo(BigDecimal.ZERO) == 0) order.setPaidAmount(order.getTotalAmount());
        return updateById(order);
    }
}
