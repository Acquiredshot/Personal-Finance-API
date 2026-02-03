package com.finance.service;

import com.finance.dto.ExpenseRequest;
import com.finance.dto.ExpenseResponse;
import com.finance.model.Category;
import com.finance.model.Expense;
import com.finance.model.User;
import com.finance.repository.CategoryRepository;
import com.finance.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private CategoryRuleEngineService ruleEngineService;

    @InjectMocks
    private ExpenseService expenseService;

    private User testUser;
    private Category testCategory;
    private Expense testExpense;
    private ExpenseRequest testRequest;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .name("Test User")
                .email("test@example.com")
                .build();

        testCategory = Category.builder()
                .id(1L)
                .name("Food")
                .user(testUser)
                .build();

        testExpense = Expense.builder()
                .id(1L)
                .description("Lunch at restaurant")
                .amount(new BigDecimal("25.50"))
                .date(LocalDate.now())
                .category(testCategory)
                .paymentMethod(Expense.PaymentMethod.CREDIT_CARD)
                .user(testUser)
                .build();

        testRequest = ExpenseRequest.builder()
                .description("Lunch at restaurant")
                .amount(new BigDecimal("25.50"))
                .date(LocalDate.now())
                .categoryId(1L)
                .paymentMethod(Expense.PaymentMethod.CREDIT_CARD)
                .build();
    }

    @Test
    void createExpense_WithCategoryId_ShouldCreateExpense() {
        // Arrange
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(expenseRepository.save(any(Expense.class))).thenReturn(testExpense);

        // Act
        ExpenseResponse response = expenseService.createExpense(testRequest, testUser);

        // Assert
        assertThat(response).isNotNull();
        assertThat(response.getDescription()).isEqualTo("Lunch at restaurant");
        assertThat(response.getAmount()).isEqualByComparingTo(new BigDecimal("25.50"));
        verify(expenseRepository, times(1)).save(any(Expense.class));
    }

    @Test
    void createExpense_WithoutCategoryId_ShouldAutoCategorize() {
        // Arrange
        testRequest.setCategoryId(null);
        when(ruleEngineService.categorizeExpense(any(Expense.class), eq(testUser)))
                .thenReturn(testCategory);
        when(expenseRepository.save(any(Expense.class))).thenReturn(testExpense);

        // Act
        ExpenseResponse response = expenseService.createExpense(testRequest, testUser);

        // Assert
        assertThat(response).isNotNull();
        verify(ruleEngineService, times(1)).categorizeExpense(any(Expense.class), eq(testUser));
        verify(expenseRepository, times(1)).save(any(Expense.class));
    }
}
