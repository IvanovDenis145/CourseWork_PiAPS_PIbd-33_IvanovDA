package org.example.API;

import org.example.Config.Constants;
import org.example.Service.ChangeStatusRq;
import org.example.Service.PurchaseRequestRq;
import org.example.Service.PurchaseRequestRs;
import org.example.Service.PurchaseRequestService;
import org.example.Pagination.PageHelper;
import org.example.Pagination.PageRs;
import org.example.Entities.Types.ProductType;
import org.example.Entities.Types.Status;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(Constants.API_URL + PurchaseRequestController.URL)
public class PurchaseRequestController {
    public static final String URL = "/purchase-request";

    private final PurchaseRequestService requestService;

    public PurchaseRequestController(PurchaseRequestService requestService) {
        this.requestService = requestService;
    }

    @GetMapping
    public PageRs<PurchaseRequestRs> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return requestService.getAll(PageHelper.toPageable(page, size));
    }

    @GetMapping("/{id}")
    public PurchaseRequestRs get(@PathVariable UUID id) {
        return requestService.get(id);
    }

    @PostMapping
    public PurchaseRequestRs create(@RequestBody @Valid PurchaseRequestRq dto) {
        return requestService.create(dto);
    }

    @PutMapping("/{id}")
    public PurchaseRequestRs update(@PathVariable UUID id, @RequestBody @Valid PurchaseRequestRq dto) {
        return requestService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        requestService.delete(id);
    }

    @GetMapping("/search")
    public PageRs<PurchaseRequestRs> searchByProductName(
            @RequestParam String name,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return requestService.searchByProductName(name, PageHelper.toPageable(page, size));
    }

    @GetMapping("/filter/division")
    public PageRs<PurchaseRequestRs> filterByDivision(
            @RequestParam UUID divisionId,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return requestService.filterByDivision(divisionId, PageHelper.toPageable(page, size));
    }

    @GetMapping("/filter/type-status")
    public PageRs<PurchaseRequestRs> filterByTypeAndStatus(
            @RequestParam ProductType type,
            @RequestParam Status status,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return requestService.filterByTypeAndStatus(type, status, PageHelper.toPageable(page, size));
    }

    @GetMapping("/agreed")
    public List<PurchaseRequestRs> getAgreedRequests() {
        return requestService.getAgreedRequests();
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'DIRECTOR')")
    public PurchaseRequestRs changeStatus(@PathVariable UUID id, @RequestBody @Valid ChangeStatusRq rq) {
        return requestService.changeStatus(id, rq);
    }
}
