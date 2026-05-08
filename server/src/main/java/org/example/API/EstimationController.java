package org.example.API;

import org.example.Config.Constants;
import org.example.Service.EstimationRq;
import org.example.Service.EstimationRs;
import org.example.Service.EstimationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(Constants.API_URL + EstimationController.URL)
public class EstimationController {
    public static final String URL = "/estimation";

    private final EstimationService estimationService;

    public EstimationController(EstimationService estimationService) {
        this.estimationService = estimationService;
    }

    @GetMapping("/provider/{providerId}")
    public List<EstimationRs> getByProvider(@PathVariable UUID providerId) {
        return estimationService.getByProvider(providerId);
    }

    @PostMapping
    public EstimationRs create(@RequestBody @Valid EstimationRq dto) {
        return estimationService.create(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        estimationService.delete(id);
    }
}
