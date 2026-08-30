package com.zhyp.mall.bill.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhyp.mall.bill.dto.BillCreateDTO;
import com.zhyp.mall.bill.entity.Bill;
import com.zhyp.mall.bill.mapper.BillMapper;
import com.zhyp.mall.bill.service.BillService;
import com.zhyp.mall.common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BillServiceImpl extends ServiceImpl<BillMapper, Bill> implements BillService {

    /**
     * 创建账单
     */
    @Override
    @Transactional
    public Bill create(Long userId, BillCreateDTO dto) {

        // 检查订单是否已经存在账单
        Bill existing = lambdaQuery().eq(Bill::getOrderId, dto.getOrderId()).one();

        if (existing != null) {
            throw new BusinessException("该订单已经存在账单");
        }

        Bill bill = new Bill();

        BeanUtils.copyProperties(dto, bill);

        // 服务端生成
        bill.setBillNo("B" + UUID.randomUUID().toString().replace("-", "").substring(0, 32));

        // 服务端设置
        bill.setUserId(userId);
        bill.setStatus(0);

        save(bill);

        return bill;
    }

    /**
     * 查询当前用户自己的账单
     */
    @Override
    public Bill getOwned(Long userId, Long id) {

        Bill bill = lambdaQuery().eq(Bill::getId, id).eq(Bill::getUserId, userId).one();

        if (bill == null) {
            throw new BusinessException("账单不存在");
        }

        return bill;
    }

    /**
     * 修改账单状态
     */
    @Override
    @Transactional
    public boolean changeStatus(Long userId, Long id, Integer status) {

        if (status == null || status < 0 || status > 3) {
            throw new BusinessException("账单状态不合法");
        }

        Bill bill = getOwned(userId, id);

        // 目前先做简单状态修改
        bill.setStatus(status);

        // 支付成功
        if (status == 1) {
            bill.setPaidAt(LocalDateTime.now());
        }

        // 恢复待支付
        else if (status == 0) {
            bill.setPaidAt(null);
        }

        return updateById(bill);
    }
}