package com.zhyp.mall.shipment.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhyp.mall.shipment.dto.TrackingCreateDTO;
import com.zhyp.mall.shipment.entity.ShipmentTracking;
import java.util.List;
public interface ShipmentTrackingService extends IService<ShipmentTracking> {
    ShipmentTracking create(Long shipmentId, TrackingCreateDTO dto);
    List<ShipmentTracking> listByShipment(Long shipmentId);
}
