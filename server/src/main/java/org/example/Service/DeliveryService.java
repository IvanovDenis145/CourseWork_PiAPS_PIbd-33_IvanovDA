package org.example.Service;

import org.example.Entities.DeliveryEntity;
import org.example.Entities.OrderEntity;
import org.example.Entities.Types.DeliveryStatus;
import org.example.Service.DeliveryRq;
import org.example.Service.DeliveryRs;
import org.example.Error.NotFoundException;
import org.example.Repository.DeliveryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final OrderService orderService;

    public DeliveryService(DeliveryRepository deliveryRepository, OrderService orderService) {
        this.deliveryRepository = deliveryRepository;
        this.orderService = orderService;
    }

    @Transactional(readOnly = true)
    public DeliveryEntity getEntity(UUID id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(DeliveryEntity.class, id));
    }

    @Transactional(readOnly = true)
    public List<DeliveryRs> getAll() {
        return deliveryRepository.findAll().stream()
                .map(DeliveryRs::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DeliveryRs get(UUID id) {
        return DeliveryRs.from(getEntity(id));
    }

    @Transactional
    public DeliveryRs create(DeliveryRq rq) {
        OrderEntity order = orderService.getEntity(rq.orderId());
        DeliveryEntity entity = new DeliveryEntity(
                rq.deliveryName(),
                rq.productsQuantity(),
                rq.allPrice(),
                rq.date(),
                rq.deliveryTime(),
                rq.status(),
                order
        );
        return DeliveryRs.from(deliveryRepository.save(entity));
    }

    @Transactional
    public DeliveryRs update(UUID id, DeliveryRq rq) {
        DeliveryEntity entity = getEntity(id);
        OrderEntity order = orderService.getEntity(rq.orderId());
        entity.setDeliveryName(rq.deliveryName());
        entity.setProductsQuantity(rq.productsQuantity());
        entity.setAllPrice(rq.allPrice());
        entity.setDate(rq.date());
        entity.setDeliveryTime(rq.deliveryTime());
        entity.setStatus(rq.status());
        entity.setOrder(order);
        return DeliveryRs.from(deliveryRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        deliveryRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public List<DeliveryRs> getDelayedOrOverdue() {
        return deliveryRepository.findDelayedOrOverdue().stream()
                .map(DeliveryRs::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DeliveryRs> getByOrder(UUID orderId) {
        return deliveryRepository.findByOrderId(orderId).stream()
                .map(DeliveryRs::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DeliveryRs> getByStatus(DeliveryStatus status) {
        return deliveryRepository.findByStatus(status).stream()
                .map(DeliveryRs::from)
                .collect(Collectors.toList());
    }
}