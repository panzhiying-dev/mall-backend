package com.zhyp.mall.shipment.controller;

import com.zhyp.mall.shipment.dto.ShipmentCreateDTO;
import com.zhyp.mall.shipment.dto.ShipmentStatusDTO;
import com.zhyp.mall.shipment.dto.TrackingCreateDTO;
import com.zhyp.mall.shipment.entity.Shipment;
import com.zhyp.mall.shipment.entity.ShipmentTracking;
import com.zhyp.mall.shipment.service.ShipmentService;
import com.zhyp.mall.shipment.service.ShipmentTrackingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/shipments")
public class ShipmentController {
    private final ShipmentService shipmentService;
    private final ShipmentTrackingService trackingService;

    @PostMapping
    public Shipment create(@Valid @RequestBody ShipmentCreateDTO dto) {
        return shipmentService.create(dto);
    }

    @GetMapping("/order/{orderId}")
    public Shipment getByOrder(@PathVariable("orderId") Long orderId) {
        return shipmentService.getByOrder(orderId);
    }

    @PatchMapping("/{id}/status")
    public boolean status(@PathVariable("id") Long id, @Valid @RequestBody ShipmentStatusDTO dto) {
        return shipmentService.updateStatus(id, dto.getStatus());
    }

    @PostMapping("/{shipmentId}/tracking")
    public ShipmentTracking addTracking(@PathVariable("shipmentId") Long shipmentId, @Valid @RequestBody TrackingCreateDTO dto) {
        return trackingService.create(shipmentId, dto);
    }

    @GetMapping("/{shipmentId}/tracking")
    public List<ShipmentTracking> tracking(@PathVariable("shipmentId") Long shipmentId) {
        return trackingService.listByShipment(shipmentId);
    }
}
