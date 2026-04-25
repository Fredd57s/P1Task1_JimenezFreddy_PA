package com.task.P1Task1_JimenezFreddy.controller;

import com.task.P1Task1_JimenezFreddy.exception.InvalidReportDataException;
import com.task.P1Task1_JimenezFreddy.exception.ReportNotFoundException;
import com.task.P1Task1_JimenezFreddy.model.Report;
import com.task.P1Task1_JimenezFreddy.service.SocialMediaReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final SocialMediaReportService reportService;

    @Autowired
    public ReportController(SocialMediaReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping("/process")
    public String submitReport(@RequestBody Report report) {
        if (report.content() == null || report.content().trim().isEmpty()) {
            throw new InvalidReportDataException("El contenido del reporte no puede estar vacío.");
        }

        reportService.processReport(report);
        return "Reporte procesado exitosamente.";
    }

    @GetMapping("/{id}")
    public Report getReport(@PathVariable String id) {
        if (id.equals("0")) {
            throw new ReportNotFoundException(id);
        }
        return new Report(id, "Contenido de prueba", "user_123");
    }
}