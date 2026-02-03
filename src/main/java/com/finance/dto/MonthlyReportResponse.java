package com.finance.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyReportResponse {
    private YearMonth month;
    private BigDecimal totalExpenses;
    private BigDecimal averageDailyExpense;
    private Map<String, BigDecimal> expensesByCategory;
    private Map<String, BigDecimal> expensesByPaymentMethod;
    private Integer totalTransactions;
    private String topCategory;
    private BigDecimal topCategoryAmount;
}
