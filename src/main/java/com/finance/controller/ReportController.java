package com.finance.controller;

import com.finance.dto.MonthlyReportResponse;
import com.finance.model.User;
import com.finance.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Reports", description = "Report generation endpoints")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/monthly")
    @Operation(summary = "Get monthly report", description = "Generates a monthly expense report with analytics")
    public ResponseEntity<MonthlyReportResponse> getMonthlyReport(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth month,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(reportService.generateMonthlyReport(user, month));
    }

    @GetMapping("/monthly/pdf")
    @Operation(summary = "Download monthly report as PDF", description = "Generates and downloads a monthly report in PDF format")
    public ResponseEntity<byte[]> downloadPdfReport(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth month,
            @AuthenticationPrincipal User user) {
        byte[] pdfBytes = reportService.generatePdfReport(user, month);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "expense-report-" + month + ".pdf");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfBytes);
    }

    @GetMapping("/monthly/excel")
    @Operation(summary = "Download monthly report as Excel", description = "Generates and downloads a monthly report in Excel format")
    public ResponseEntity<byte[]> downloadExcelReport(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth month,
            @AuthenticationPrincipal User user) {
        byte[] excelBytes = reportService.generateExcelReport(user, month);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDispositionFormData("attachment", "expense-report-" + month + ".xlsx");
        
        return ResponseEntity.ok()
                .headers(headers)
                .body(excelBytes);
    }
}
