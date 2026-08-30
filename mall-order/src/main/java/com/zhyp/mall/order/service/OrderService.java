package com.zhyp.mall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhyp.mall.order.dto.OrderCreateDTO;
import com.zhyp.mall.order.entity.Order;

public interface OrderService extends IService<Order> {
    Order create(Long userId, OrderCreateDTO dto);
    Order getOwned(Long userId, Long id);
    boolean updateStatus(Long userId, Long id, Integer status);
}
