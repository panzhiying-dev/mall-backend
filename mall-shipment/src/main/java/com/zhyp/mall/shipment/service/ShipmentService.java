package com.zhyp.mall.shipment.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhyp.mall.shipment.dto.ShipmentCreateDTO;
import com.zhyp.mall.shipment.entity.Shipment;
public interface ShipmentService extends IService<Shipment> {
    Shipment create(ShipmentCreateDTO dto);
    Shipment getByOrder(Long orderId);
    boolean updateStatus(Long id, Integer status);
}
