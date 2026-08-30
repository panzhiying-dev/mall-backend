package com.zhyp.mall.bill.controller;

import com.zhyp.mall.bill.dto.BillCreateDTO;
import com.zhyp.mall.bill.dto.BillStatusDTO;
import com.zhyp.mall.bill.entity.Bill;
import com.zhyp.mall.bill.service.BillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bills")
public class BillController {
    private final BillService billService;

    @PostMapping
    public Bill create(@Valid @RequestBody BillCreateDTO dto) {
        return billService.create(userId(), dto);
    }

    @GetMapping("/{id}")
    public Bill get(@PathVariable("id") Long id) {
        return billService.getOwned(userId(), id);
    }

    @GetMapping
    public List<Bill> list() {
        return billService.lambdaQuery().eq(Bill::getUserId, userId()).orderByDesc(Bill::getCreatedAt).list();
    }

    @PatchMapping("/{id}/status")
    public boolean status(@PathVariable("id") Long id, @Valid @RequestBody BillStatusDTO dto) {
        return billService.changeStatus(userId(), id, dto.getStatus());
    }

    private Long userId() {
        return (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
