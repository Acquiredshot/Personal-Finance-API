package com.finance.service;

import com.finance.model.Category;
import com.finance.model.CategoryRule;
import com.finance.model.Expense;
import com.finance.model.User;
import com.finance.repository.CategoryRepository;
import com.finance.repository.CategoryRuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Pattern;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryRuleEngineService {

    private final CategoryRuleRepository ruleRepository;
    private final CategoryRepository categoryRepository;

    /**
     * Categorize an expense based on defined rules
     * @param expense The expense to categorize
     * @param user The user who owns the expense
     * @return The matched category or a default "Uncategorized" category
     */
    public Category categorizeExpense(Expense expense, User user) {
        List<CategoryRule> rules = ruleRepository.findAllByUserIdOrderByPriorityDesc(user.getId());

        for (CategoryRule rule : rules) {
            if (matchesRule(expense, rule)) {
                log.info("Expense '{}' matched rule '{}' for category '{}'",
                        expense.getDescription(), rule.getPattern(), rule.getCategory().getName());
                return rule.getCategory();
            }
        }

        // Return default uncategorized category
        return getOrCreateUncategorizedCategory(user);
    }

    private boolean matchesRule(Expense expense, CategoryRule rule) {
        return switch (rule.getType()) {
            case DESCRIPTION_CONTAINS -> 
                expense.getDescription().toLowerCase().contains(rule.getPattern().toLowerCase());
            
            case DESCRIPTION_MATCHES -> {
                try {
                    Pattern pattern = Pattern.compile(rule.getPattern(), Pattern.CASE_INSENSITIVE);
                    yield pattern.matcher(expense.getDescription()).find();
                } catch (Exception e) {
                    log.error("Invalid regex pattern: {}", rule.getPattern(), e);
                    yield false;
                }
            }
            
            case AMOUNT_GREATER_THAN -> {
                try {
                    BigDecimal threshold = new BigDecimal(rule.getPattern());
                    yield expense.getAmount().compareTo(threshold) > 0;
                } catch (NumberFormatException e) {
                    log.error("Invalid amount threshold: {}", rule.getPattern(), e);
                    yield false;
                }
            }
            
            case AMOUNT_LESS_THAN -> {
                try {
                    BigDecimal threshold = new BigDecimal(rule.getPattern());
                    yield expense.getAmount().compareTo(threshold) < 0;
                } catch (NumberFormatException e) {
                    log.error("Invalid amount threshold: {}", rule.getPattern(), e);
                    yield false;
                }
            }
            
            case AMOUNT_EQUALS -> {
                try {
                    BigDecimal amount = new BigDecimal(rule.getPattern());
                    yield expense.getAmount().compareTo(amount) == 0;
                } catch (NumberFormatException e) {
                    log.error("Invalid amount: {}", rule.getPattern(), e);
                    yield false;
                }
            }
        };
    }

    private Category getOrCreateUncategorizedCategory(User user) {
        return categoryRepository.findByUserAndName(user, "Uncategorized")
                .orElseGet(() -> {
                    Category category = Category.builder()
                            .user(user)
                            .name("Uncategorized")
                            .description("Auto-generated category for uncategorized expenses")
                            .color("#9ca3af")
                            .icon("question")
                            .build();
                    return categoryRepository.save(category);
                });
    }
}
