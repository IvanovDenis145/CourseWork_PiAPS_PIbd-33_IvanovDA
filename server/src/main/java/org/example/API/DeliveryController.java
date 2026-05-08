package org.example.API;

import org.example.Config.Constants;
import org.example.Service.DeliveryRq;
import org.example.Service.DeliveryRs;
import org.example.Service.DeliveryService;
import org.example.Entities.Types.DeliveryStatus;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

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
}
