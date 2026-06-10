package org.example.Service;

import org.example.Entities.OrderEntity;
import org.example.Entities.PurchasePlanEntity;
import org.example.Entities.PurchaseRequestPurchasePlanEntity;
import org.example.Entities.Types.Status;
import org.example.Pagination.PageRs;
import org.example.Service.OrderRq;
import org.example.Service.OrderRs;
import org.example.Error.NotFoundException;
import org.example.Repository.OrderRepository;
import org.example.Util.DateValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository orderRepository;
    private final PurchasePlanService planService;

    public OrderService(OrderRepository orderRepository, PurchasePlanService planService) {
        this.orderRepository = orderRepository;
        this.planService = planService;
    }

    @Transactional(readOnly = true)
    public OrderEntity getEntity(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(OrderEntity.class, id));
    }

    @Transactional(readOnly = true)
    public PageRs<OrderRs> getAll(Pageable pageable) {
        return PageRs.from(orderRepository.findAllWithPlan(pageable), OrderRs::from);
    }

    @Transactional(readOnly = true)
    public OrderRs get(UUID id) {
        return OrderRs.from(getEntity(id));
    }

    @Transactional
    public OrderRs create(OrderRq rq) {
        log.info("Создание заказа на основе плана: {}", rq.purchasePlanId());
        DateValidator.validateDate(rq.date(), "Дата заказа");
        PurchasePlanEntity plan = planService.getEntity(rq.purchasePlanId());
        if (plan.getStatus() != Status.Agreed) {
            throw new IllegalStateException("План закупок не утверждён");
        }
        int totalQty = 0;
        float totalPrice = 0.0f;
        for (PurchaseRequestPurchasePlanEntity link : plan.getRequestLinks()) {
            totalQty += link.getQuantity();
            totalPrice += link.getPurchaseRequest().getPrice() * link.getQuantity();
        }
        OrderEntity order = new OrderEntity(
                rq.orderName(), totalQty, rq.date(), totalPrice, plan
        );
        log.info("Заказ создан: ID={}, сумма={}, количество={}", order.getId(), order.getAllPrice(), order.getProductsQuantity());
        return OrderRs.from(orderRepository.save(order));
    }

    @Transactional
    public OrderRs update(UUID id, OrderRq rq) {
        log.info("Обновление заказа с ID: {}", id);
        DateValidator.validateDate(rq.date(), "Дата заказа");
        OrderEntity order = getEntity(id);
        PurchasePlanEntity newPlan = planService.getEntity(rq.purchasePlanId());
        if (newPlan.getStatus() != Status.Agreed) {
            throw new IllegalStateException("Новый план закупок не утверждён");
        }
        order.setOrderName(rq.orderName());
        order.setDate(rq.date());
        order.setPurchasePlan(newPlan);
        // пересчитываем количество и цену из нового плана
        int totalQty = 0;
        float totalPrice = 0.0f;
        for (PurchaseRequestPurchasePlanEntity link : newPlan.getRequestLinks()) {
            totalQty += link.getQuantity();
            totalPrice += link.getPurchaseRequest().getPrice() * link.getQuantity();
        }
        order.setProductsQuantity(totalQty);
        order.setAllPrice(totalPrice);
        log.info("Заказ с ID {} обновлён", id);
        return OrderRs.from(orderRepository.save(order));
    }

    @Transactional
    public void delete(UUID id) {
        log.warn("Удаление заказа с ID: {}", id);
        orderRepository.delete(getEntity(id));
        log.info("Заказ с ID {} удалён", id);
    }

    @Transactional(readOnly = true)
    public PageRs<OrderRs> searchByName(String name, Pageable pageable) {
        return PageRs.from(orderRepository.searchByName(name, pageable), OrderRs::from);
    }

    @Transactional(readOnly = true)
    public PageRs<OrderRs> filterByDateRange(LocalDate start, LocalDate end, Pageable pageable) {
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Дата начала не может быть позже даты окончания");
        }
        DateValidator.validateDate(start, "Дата начала");
        DateValidator.validateDate(end, "Дата окончания");
        return PageRs.from(orderRepository.findByDateBetween(start, end, pageable), OrderRs::from);
    }

    @Transactional(readOnly = true)
    public List<OrderRs> getOrdersWithActiveDeliveries() {
        return orderRepository.findOrdersWithActiveDeliveries().stream()
                .map(OrderRs::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OrderRs> getOrdersWithDelayedDeliveries() {
        return orderRepository.findOrdersWithDelayedDeliveries().stream()
                .map(OrderRs::from)
                .collect(Collectors.toList());
    }
}