package com.finance.dto;

import com.finance.model.Expense;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseResponse {
    private Long id;
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    private CategoryResponse category;
    private Expense.PaymentMethod paymentMethod;
    private String notes;
    private String receipt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
