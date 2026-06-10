package org.example.API;

import org.example.Config.Constants;
import org.example.Service.DeliveryRq;
import org.example.Service.DeliveryRs;
import org.example.Service.DeliveryService;
import org.example.Entities.Types.DeliveryStatus;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(Constants.API_URL + DeliveryController.URL)
public class DeliveryController {
    public static final String URL = "/delivery";

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @GetMapping
    public List<DeliveryRs> getAll() {
        return deliveryService.getAll();
    }

    @GetMapping("/{id}")
    public DeliveryRs get(@PathVariable UUID id) {
        return deliveryService.get(id);
    }

    @PostMapping
    public DeliveryRs create(@RequestBody @Valid DeliveryRq dto) {
        return deliveryService.create(dto);
    }

    @PutMapping("/{id}")
    public DeliveryRs update(@PathVariable UUID id, @RequestBody @Valid DeliveryRq dto) {
        return deliveryService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        deliveryService.delete(id);
    }

    @GetMapping("/delayed")
    public List<DeliveryRs> getDelayedOrOverdue() {
        return deliveryService.getDelayedOrOverdue();
    }

    @GetMapping("/order/{orderId}")
    public List<DeliveryRs> getByOrder(@PathVariable UUID orderId) {
        return deliveryService.getByOrder(orderId);
    }

    @GetMapping("/status/{status}")
    public List<DeliveryRs> getByStatus(@PathVariable DeliveryStatus status) {
        return deliveryService.getByStatus(status);
    }

    @GetMapping("/filter/date-range")
    public List<DeliveryRs> filterByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return deliveryService.getByDateRange(start, end);
    }

    @GetMapping("/filter/order-name")
    public List<DeliveryRs> filterByOrderName(@RequestParam String orderName) {
        return deliveryService.getByOrderName(orderName);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public DeliveryRs changeStatus(@PathVariable UUID id, @RequestParam DeliveryStatus status) {
        return deliveryService.changeStatus(id, status);
    }
}
