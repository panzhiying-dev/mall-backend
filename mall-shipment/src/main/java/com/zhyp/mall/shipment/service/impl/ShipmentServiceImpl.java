package com.zhyp.mall.shipment.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhyp.mall.common.exception.BusinessException;
import com.zhyp.mall.shipment.dto.ShipmentCreateDTO;
import com.zhyp.mall.shipment.entity.Shipment;
import com.zhyp.mall.shipment.mapper.ShipmentMapper;
import com.zhyp.mall.shipment.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
@Service @RequiredArgsConstructor
public class ShipmentServiceImpl extends ServiceImpl<ShipmentMapper, Shipment> implements ShipmentService {
    @Override public Shipment create(ShipmentCreateDTO dto) {
        if (lambdaQuery().eq(Shipment::getShipmentNo, dto.getShipmentNo()).exists()) throw new BusinessException("运单号已存在");
        Shipment shipment = new Shipment(); BeanUtils.copyProperties(dto, shipment); shipment.setStatus(0); save(shipment); return shipment;
    }
    @Override public Shipment getByOrder(Long orderId) {
        Shipment shipment = lambdaQuery().eq(Shipment::getOrderId, orderId).one();
        if (shipment == null) throw new BusinessException("物流信息不存在"); return shipment;
    }
    @Override public boolean updateStatus(Long id, Integer status) {
        if (status < 0 || status > 5) throw new BusinessException("物流状态不合法");
        Shipment shipment = getById(id); if (shipment == null) throw new BusinessException("物流信息不存在");
        shipment.setStatus(status); shipment.setDeliveredAt(status == 4 ? LocalDateTime.now() : null); return updateById(shipment);
    }
}
