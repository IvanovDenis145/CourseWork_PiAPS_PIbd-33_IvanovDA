package org.example.API;

import org.example.Config.Constants;
import org.example.Service.DivisionRq;
import org.example.Service.DivisionRs;
import org.example.Service.DivisionService;
import org.example.Entities.Types.Division_Type;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(Constants.API_URL + DivisionController.URL)
public class DivisionController {
    public static final String URL = "/division";

    private final DivisionService divisionService;

    public DivisionController(DivisionService divisionService) {
        this.divisionService = divisionService;
    }

    @GetMapping
    public List<DivisionRs> getAll() {
        return divisionService.getAll();
    }

    @GetMapping("/{id}")
    public DivisionRs get(@PathVariable UUID id) {
        return divisionService.get(id);
    }

    @PostMapping
    public DivisionRs create(@RequestBody @Valid DivisionRq dto) {
        return divisionService.create(dto);
    }

    @PutMapping("/{id}")
    public DivisionRs update(@PathVariable UUID id, @RequestBody @Valid DivisionRq dto) {
        return divisionService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        divisionService.delete(id);
    }

    @GetMapping("/type/{type}")
    public List<DivisionRs> getByType(@PathVariable Division_Type type) {
        return divisionService.getByType(type);
    }
}
