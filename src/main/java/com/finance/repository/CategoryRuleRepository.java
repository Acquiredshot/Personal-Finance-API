package com.finance.repository;

import com.finance.model.CategoryRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRuleRepository extends JpaRepository<CategoryRule, Long> {
    
    @Query("SELECT cr FROM CategoryRule cr WHERE cr.category.user.id = :userId ORDER BY cr.priority DESC")
    List<CategoryRule> findAllByUserIdOrderByPriorityDesc(@Param("userId") Long userId);
    
    List<CategoryRule> findByCategoryIdOrderByPriorityDesc(Long categoryId);
}
