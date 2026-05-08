package org.example.Service;

import org.example.Repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final PurchasePlanRepository planRepository;
    private final OrderRepository orderRepository;
    private final DeliveryRepository deliveryRepository;

    public ReportService(PurchasePlanRepository planRepository,
                         OrderRepository orderRepository,
                         DeliveryRepository deliveryRepository) {
        this.planRepository = planRepository;
        this.orderRepository = orderRepository;
        this.deliveryRepository = deliveryRepository;
    }

    @Transactional(readOnly = true)
    public Map<UUID, List<Object[]>> getPurchaseSummaryByProvider(LocalDate start, LocalDate end) {
        List<Object[]> results = planRepository.getPurchasePlanSummaryByProvider(start, end);
        return results.stream()
                .collect(Collectors.groupingBy(arr -> (UUID) arr[0]));
    }

    @Transactional(readOnly = true)
    public Double getTotalOrdersPrice(LocalDate start, LocalDate end) {
        Double sum = orderRepository.sumAllPriceBetweenDates(start, end);
        return sum != null ? sum : 0.0;
    }

    @Transactional(readOnly = true)
    public Integer getTotalDeliveredQuantity(LocalDate start, LocalDate end) {
        Integer qty = deliveryRepository.sumProductsQuantityBetweenDates(start, end);
        return qty != null ? qty : 0;
    }
}