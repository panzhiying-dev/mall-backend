package com.zhyp.mall.bill.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhyp.mall.bill.dto.BillCreateDTO;
import com.zhyp.mall.bill.entity.Bill;

public interface BillService extends IService<Bill> {
    Bill create(Long userId, BillCreateDTO dto);
    Bill getOwned(Long userId, Long id);
    boolean changeStatus(Long userId, Long id, Integer status);
}
