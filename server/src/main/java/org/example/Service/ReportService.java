package org.example.Service;

import org.example.Repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ReportService {
    private static final Logger log = LoggerFactory.getLogger(ReportService.class);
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
    public List<ProviderPurchaseSummaryDto> getPurchaseSummaryByProvider(LocalDate start, LocalDate end) {
        log.info("Формирование отчёта по поставщикам за период {} – {}", start, end);
        List<Object[]> results = planRepository.getPurchasePlanSummaryWithProviderName(start, end);
        return results.stream()
                .map(arr -> new ProviderPurchaseSummaryDto(
                        (UUID) arr[0],   // providerId (UUID как строка)
                        (String) arr[1],   // providerName
                        (Long) arr[2],     // planCount
                        (Double) arr[3]    // totalSum
                ))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Double getTotalOrdersPrice(LocalDate start, LocalDate end) {
        log.info("Расчёт общей стоимости заказов за период {} – {}", start, end);
        Double sum = orderRepository.sumAllPriceBetweenDates(start, end);
        log.debug("Общая стоимость заказов: {}", sum);
        return sum != null ? sum : 0.0;
    }

    @Transactional(readOnly = true)
    public Integer getTotalDeliveredQuantity(LocalDate start, LocalDate end) {
        log.info("Расчёт общего объёма поставок за период {} – {}", start, end);
        Integer qty = deliveryRepository.sumProductsQuantityBetweenDates(start, end);
        log.debug("Общий объём поставок: {}", qty);
        return qty != null ? qty : 0;
    }
}