package com.zhyp.mall.order.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhyp.mall.order.dto.OrderCreateDTO;
import com.zhyp.mall.order.dto.OrderStatusDTO;
import com.zhyp.mall.order.entity.Order;
import com.zhyp.mall.order.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public Order create(@Valid @RequestBody OrderCreateDTO dto) {
        return orderService.create(userId(), dto);
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable("id") Long id) {
        return orderService.getOwned(userId(), id);
    }

    @GetMapping
    public Page<Order> list(@RequestParam(name = "current", defaultValue = "1") long current, @RequestParam(name = "size", defaultValue = "10") long size) {
        return orderService.lambdaQuery().eq(Order::getUserId, userId()).orderByDesc(Order::getCreatedAt).page(new Page<>(Math.max(current, 1), Math.min(Math.max(size, 1), 100)));
    }

    @PatchMapping("/{id}/status")
    public boolean updateStatus(@PathVariable Long id, @Valid @RequestBody OrderStatusDTO dto) {
        return orderService.updateStatus(userId(), id, dto.getStatus());
    }

    private Long userId() {
        return (Long) authentication().getPrincipal();
    }

    private Authentication authentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }
}
