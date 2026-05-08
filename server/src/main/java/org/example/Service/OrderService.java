package org.example.Service;

import org.example.Entities.OrderEntity;
import org.example.Entities.PurchasePlanEntity;
import org.example.Pagination.PageRs;
import org.example.Service.OrderRq;
import org.example.Service.OrderRs;
import org.example.Error.NotFoundException;
import org.example.Repository.OrderRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderService {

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
        return PageRs.from(orderRepository.findAll(pageable), OrderRs::from);
    }

    @Transactional(readOnly = true)
    public OrderRs get(UUID id) {
        return OrderRs.from(getEntity(id));
    }

    @Transactional
    public OrderRs create(OrderRq rq) {
        PurchasePlanEntity plan = planService.getEntity(rq.purchasePlanId());
        if (plan.getOrder() != null) {
            throw new IllegalStateException("План уже имеет связанный заказ");
        }
        OrderEntity entity = new OrderEntity(
                rq.orderName(),
                rq.productsQuantity(),
                rq.date(),
                rq.allPrice(),
                plan
        );
        return OrderRs.from(orderRepository.save(entity));
    }

    @Transactional
    public OrderRs update(UUID id, OrderRq rq) {
        OrderEntity entity = getEntity(id);
        PurchasePlanEntity plan = planService.getEntity(rq.purchasePlanId());
        entity.setOrderName(rq.orderName());
        entity.setProductsQuantity(rq.productsQuantity());
        entity.setAllPrice(rq.allPrice());
        entity.setDate(rq.date());
        entity.setPurchasePlan(plan);
        return OrderRs.from(orderRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        orderRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public PageRs<OrderRs> searchByName(String name, Pageable pageable) {
        return PageRs.from(orderRepository.searchByName(name, pageable), OrderRs::from);
    }

    @Transactional(readOnly = true)
    public PageRs<OrderRs> filterByDateRange(LocalDate start, LocalDate end, Pageable pageable) {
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