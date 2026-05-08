package org.example.API;

import org.example.Service.ProviderRq;
import org.example.Service.ProviderRs;
import org.example.Service.ProviderService;
import org.example.Pagination.PageHelper;
import org.example.Pagination.PageRs;
import org.example.Config.*;
import org.example.Entities.Types.Product_Type;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping(Constants.API_URL + ProviderController.URL)
public class ProviderController {
    public static final String URL = "/provider";

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService){
        this.providerService = providerService;
    }

    @GetMapping
    public PageRs<ProviderRs> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return providerService.getAll(PageHelper.toPageable(page, size));
    }

    @GetMapping("/{id}")
    public ProviderRs get(@PathVariable UUID id) {
        return providerService.get(id);
    }

    @PostMapping
    public ProviderRs create(@RequestBody @Valid ProviderRq dto) {
        return providerService.create(dto);
    }

    @PutMapping("/{id}")
    public ProviderRs update(@PathVariable UUID id, @RequestBody @Valid ProviderRq dto) {
        return providerService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        providerService.delete(id);
    }

    @GetMapping("/search")
    public PageRs<ProviderRs> searchByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return providerService.searchByName(name, PageHelper.toPageable(page, size));
    }

    @GetMapping("/filter/type")
    public PageRs<ProviderRs> filterByType(
            @RequestParam Product_Type type,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return providerService.filterByType(type, PageHelper.toPageable(page, size));
    }

    @GetMapping("/filter/estimation")
    public PageRs<ProviderRs> filterByEstimation(
            @RequestParam Double min,
            @RequestParam Double max,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return providerService.filterByEstimation(min, max, PageHelper.toPageable(page, size));
    }
}
