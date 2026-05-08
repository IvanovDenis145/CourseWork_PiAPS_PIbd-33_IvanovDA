package org.example.API;

import org.example.Config.Constants;
import org.example.Service.OrderRq;
import org.example.Service.OrderRs;
import org.example.Service.OrderService;
import org.example.Pagination.PageHelper;
import org.example.Pagination.PageRs;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(Constants.API_URL + OrderController.URL)
public class OrderController {
    public static final String URL = "/order";

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public PageRs<OrderRs> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return orderService.getAll(PageHelper.toPageable(page, size));
    }

    @GetMapping("/{id}")
    public OrderRs get(@PathVariable UUID id) {
        return orderService.get(id);
    }

    @PostMapping
    public OrderRs create(@RequestBody @Valid OrderRq dto) {
        return orderService.create(dto);
    }

    @PutMapping("/{id}")
    public OrderRs update(@PathVariable UUID id, @RequestBody @Valid OrderRq dto) {
        return orderService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        orderService.delete(id);
    }

    @GetMapping("/search")
    public PageRs<OrderRs> searchByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return orderService.searchByName(name, PageHelper.toPageable(page, size));
    }

    @GetMapping("/filter/date-range")
    public PageRs<OrderRs> filterByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return orderService.filterByDateRange(start, end, PageHelper.toPageable(page, size));
    }

    @GetMapping("/active-deliveries")
    public List<OrderRs> getOrdersWithActiveDeliveries() {
        return orderService.getOrdersWithActiveDeliveries();
    }

    @GetMapping("/delayed-deliveries")
    public List<OrderRs> getOrdersWithDelayedDeliveries() {
        return orderService.getOrdersWithDelayedDeliveries();
    }
}
