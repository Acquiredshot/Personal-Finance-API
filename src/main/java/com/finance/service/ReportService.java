package com.finance.service;

import com.finance.dto.MonthlyReportResponse;
import com.finance.model.Expense;
import com.finance.model.User;
import com.finance.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ExpenseRepository expenseRepository;
    private final PdfReportService pdfReportService;
    private final ExcelReportService excelReportService;

    @Transactional(readOnly = true)
    public MonthlyReportResponse generateMonthlyReport(User user, YearMonth month) {
        LocalDate startDate = month.atDay(1);
        LocalDate endDate = month.atEndOfMonth();

        List<Expense> expenses = expenseRepository.findByUserAndDateBetween(user, startDate, endDate);

        BigDecimal totalExpenses = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal averageDailyExpense = totalExpenses
                .divide(BigDecimal.valueOf(month.lengthOfMonth()), 2, RoundingMode.HALF_UP);

        Map<String, BigDecimal> expensesByCategory = expenses.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getCategory() != null ? e.getCategory().getName() : "Uncategorized",
                        Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)
                ));

        Map<String, BigDecimal> expensesByPaymentMethod = expenses.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getPaymentMethod().name(),
                        Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)
                ));

        String topCategory = expensesByCategory.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");

        BigDecimal topCategoryAmount = expensesByCategory.getOrDefault(topCategory, BigDecimal.ZERO);

        return MonthlyReportResponse.builder()
                .month(month)
                .totalExpenses(totalExpenses)
                .averageDailyExpense(averageDailyExpense)
                .expensesByCategory(expensesByCategory)
                .expensesByPaymentMethod(expensesByPaymentMethod)
                .totalTransactions(expenses.size())
                .topCategory(topCategory)
                .topCategoryAmount(topCategoryAmount)
                .build();
    }

    public byte[] generatePdfReport(User user, YearMonth month) {
        MonthlyReportResponse report = generateMonthlyReport(user, month);
        return pdfReportService.generatePdfReport(user, report);
    }

    public byte[] generateExcelReport(User user, YearMonth month) {
        MonthlyReportResponse report = generateMonthlyReport(user, month);
        LocalDate startDate = month.atDay(1);
        LocalDate endDate = month.atEndOfMonth();
        List<Expense> expenses = expenseRepository.findByUserAndDateBetween(user, startDate, endDate);
        return excelReportService.generateExcelReport(user, report, expenses);
    }
}
