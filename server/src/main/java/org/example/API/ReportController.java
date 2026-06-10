package org.example.API;

import org.example.Config.Constants;
import org.example.Service.ProviderPurchaseSummaryDto;
import org.example.Service.ReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping(Constants.API_URL + ReportController.URL)
public class ReportController {
    public static final String URL = "/report";

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/purchase-summary")
    public List<ProviderPurchaseSummaryDto> getPurchaseSummaryByProvider(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return reportService.getPurchaseSummaryByProvider(start, end);
    }

    @GetMapping("/total-orders-price")
    public Double getTotalOrdersPrice(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return reportService.getTotalOrdersPrice(start, end);
    }

    @GetMapping("/total-delivered-quantity")
    public Integer getTotalDeliveredQuantity(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return reportService.getTotalDeliveredQuantity(start, end);
    }
}
