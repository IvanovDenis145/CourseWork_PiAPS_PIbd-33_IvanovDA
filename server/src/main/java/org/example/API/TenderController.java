package org.example.API;

import org.example.Config.Constants;
import org.example.Service.TenderRq;
import org.example.Service.TenderRs;
import org.example.Service.TenderService;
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
@RequestMapping(Constants.API_URL + TenderController.URL)
public class TenderController {
    public static final String URL = "/tender";

    private final TenderService tenderService;

    public TenderController(TenderService tenderService) {
        this.tenderService = tenderService;
    }

    @GetMapping
    public PageRs<TenderRs> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size) {
        return tenderService.getAll(PageHelper.toPageable(page, size));
    }

    @GetMapping("/{id}")
    public TenderRs get(@PathVariable UUID id) {
        return tenderService.get(id);
    }

    // Эндпоинт для детальной страницы (можно использовать тот же get)
    // Если нужен отдельный, можно оставить
    @GetMapping("/{id}/details")
    public TenderRs getTenderDetails(@PathVariable UUID id) {
        return tenderService.get(id);
    }

    @PostMapping
    public TenderRs create(@RequestBody @Valid TenderRq dto) {
        return tenderService.create(dto);
    }

    @PutMapping("/{id}")
    public TenderRs update(@PathVariable UUID id, @RequestBody @Valid TenderRq dto) {
        return tenderService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        tenderService.delete(id);
    }

    @PostMapping("/{tenderId}/add-provider/{providerId}")
    public void addProviderToTender(
            @PathVariable UUID tenderId,
            @PathVariable UUID providerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate participationDate) {
        tenderService.addProviderToTender(tenderId, providerId, participationDate);
    }

    @GetMapping("/search")
    public List<TenderRs> searchByName(@RequestParam String name) {
        return tenderService.searchByName(name);
    }
}