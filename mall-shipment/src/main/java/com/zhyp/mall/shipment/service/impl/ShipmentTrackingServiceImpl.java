package com.zhyp.mall.shipment.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhyp.mall.common.exception.BusinessException;
import com.zhyp.mall.shipment.dto.TrackingCreateDTO;
import com.zhyp.mall.shipment.entity.ShipmentTracking;
import com.zhyp.mall.shipment.mapper.ShipmentTrackingMapper;
import com.zhyp.mall.shipment.mapper.ShipmentMapper;
import com.zhyp.mall.shipment.service.ShipmentTrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @RequiredArgsConstructor
public class ShipmentTrackingServiceImpl extends ServiceImpl<ShipmentTrackingMapper, ShipmentTracking> implements ShipmentTrackingService {
    private final ShipmentMapper shipmentMapper;
    @Override public ShipmentTracking create(Long shipmentId, TrackingCreateDTO dto) {
        if (shipmentMapper.selectById(shipmentId) == null) throw new BusinessException("物流信息不存在");
        if (dto.getStatus() < 1 || dto.getStatus() > 6) throw new BusinessException("轨迹状态不合法");
        ShipmentTracking tracking = new ShipmentTracking(); BeanUtils.copyProperties(dto, tracking); tracking.setShipmentId(shipmentId); save(tracking); return tracking;
    }
    @Override public List<ShipmentTracking> listByShipment(Long shipmentId) { return lambdaQuery().eq(ShipmentTracking::getShipmentId, shipmentId).orderByDesc(ShipmentTracking::getOccurredAt).list(); }
}
