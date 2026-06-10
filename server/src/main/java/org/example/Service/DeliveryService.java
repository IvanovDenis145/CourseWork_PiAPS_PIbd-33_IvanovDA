package org.example.Service;

import org.example.Entities.DeliveryEntity;
import org.example.Entities.OrderEntity;
import org.example.Entities.Types.DeliveryStatus;
import org.example.Service.DeliveryRq;
import org.example.Service.DeliveryRs;
import org.example.Error.NotFoundException;
import org.example.Repository.DeliveryRepository;
import org.example.Util.DateValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DeliveryService {

    private static final Logger log = LoggerFactory.getLogger(DeliveryService.class);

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
        log.info("Создание поставки для заказа: {}", rq.orderId());
        DateValidator.validateDate(rq.date(), "Дата отправки");
        DateValidator.validateDate(rq.deliveryTime(), "Ожидаемая дата поставки");
        OrderEntity order = orderService.getEntity(rq.orderId());
        DeliveryEntity entity = new DeliveryEntity(
                rq.deliveryName(),
                order.getProductsQuantity(),
                order.getAllPrice(),
                rq.date(),
                rq.deliveryTime(),
                rq.status(),
                order
        );
        log.info("Поставка создана: ID={}, статус={}", entity.getId(), entity.getStatus());
        return DeliveryRs.from(deliveryRepository.save(entity));
    }

    @Transactional
    public DeliveryRs update(UUID id, DeliveryRq rq) {
        log.info("Обновление поставки с ID: {}", id);
        DateValidator.validateDate(rq.date(), "Дата отправки");
        DateValidator.validateDate(rq.deliveryTime(), "Ожидаемая дата поставки");
        DeliveryEntity entity = getEntity(id);
        OrderEntity newOrder = orderService.getEntity(rq.orderId());
        entity.setDeliveryName(rq.deliveryName());
        entity.setDate(rq.date());
        entity.setDeliveryTime(rq.deliveryTime());
        entity.setStatus(rq.status());
        entity.setOrder(newOrder);
        // пересчитываем количество и цену из нового заказа
        entity.setProductsQuantity(newOrder.getProductsQuantity());
        entity.setAllPrice(newOrder.getAllPrice());
        log.info("Поставка с ID {} обновлена", id);
        return DeliveryRs.from(deliveryRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        log.warn("Удаление поставки с ID: {}", id);
        deliveryRepository.delete(getEntity(id));
        log.info("Поставщик с ID {} удалён", id);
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

    @Transactional(readOnly = true)
    public List<DeliveryRs> getByDateRange(LocalDate start, LocalDate end) {
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Дата начала не может быть позже даты окончания");
        }
        DateValidator.validateDate(start, "Дата начала");
        DateValidator.validateDate(end, "Дата окончания");
        return deliveryRepository.findByDateBetween(start, end).stream()
                .map(DeliveryRs::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DeliveryRs> getByOrderName(String orderName) {
        if (orderName == null || orderName.isBlank()) {
            return getAll();
        }
        return deliveryRepository.findByOrderNameContainingIgnoreCase(orderName).stream()
                .map(DeliveryRs::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public DeliveryRs changeStatus(UUID id, DeliveryStatus newStatus) {
        log.info("Изменение статуса поставки ID: {} на {}", id, newStatus);
        DeliveryEntity entity = getEntity(id);
        entity.setStatus(newStatus);
        log.info("Статус поставки ID {} изменён на {}", id, newStatus);
        return DeliveryRs.from(deliveryRepository.save(entity));
    }
}