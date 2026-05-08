package org.example.API;

import org.example.Config.Constants;
import org.example.Service.PurchasePlanRq;
import org.example.Service.PurchasePlanRs;
import org.example.Service.PurchasePlanService;
import org.example.Pagination.PageHelper;
import org.example.Pagination.PageRs;
import org.example.Entities.Types.Status;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(Constants.API_URL + PurchasePlanController.URL)
public class PurchasePlanController {
    public static final String URL = "/purchase-plan";

    private final PurchasePlanService planService;

    public PurchasePlanController(PurchasePlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public PageRs<PurchasePlanRs> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return planService.getAll(PageHelper.toPageable(page, size));
    }

    @GetMapping("/{id}")
    public PurchasePlanRs get(@PathVariable UUID id) {
        return planService.get(id);
    }

    @PostMapping
    public PurchasePlanRs create(@RequestBody @Valid PurchasePlanRq dto) {
        return planService.create(dto);
    }

    @PutMapping("/{id}")
    public PurchasePlanRs update(@PathVariable UUID id, @RequestBody @Valid PurchasePlanRq dto) {
        return planService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        planService.delete(id);
    }

    @PostMapping("/{planId}/add-request/{requestId}")
    public void addRequestToPlan(
            @PathVariable UUID planId,
            @PathVariable UUID requestId,
            @RequestParam int quantity) {
        planService.addRequestToPlan(planId, requestId, quantity);
    }

    @GetMapping("/ready-for-order")
    public List<PurchasePlanRs> getPlansReadyForOrder() {
        return planService.getPlansReadyForOrder();
    }

    @GetMapping("/filter/status")
    public PageRs<PurchasePlanRs> filterByStatus(
            @RequestParam Status status,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return planService.filterByStatus(status, PageHelper.toPageable(page, size));
    }

    @GetMapping("/filter/date-range")
    public PageRs<PurchasePlanRs> filterByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return planService.filterByDateRange(start, end, PageHelper.toPageable(page, size));
    }
}
