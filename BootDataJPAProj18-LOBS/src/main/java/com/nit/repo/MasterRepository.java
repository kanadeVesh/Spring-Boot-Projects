package com.nit.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nit.entity.MasterRecord;


public interface MasterRepository extends JpaRepository<MasterRecord, Long> {

    // Finder Methods
    List<MasterRecord> findByStartDateAfter(LocalDate date);
    List<MasterRecord> findByEndDateBefore(LocalDate date);
    List<MasterRecord> findByBudgetGreaterThan(Double amount);
    List<MasterRecord> findByClientNameStartingWith(String prefix);
    List<MasterRecord> findByCompletedTrue();
    List<MasterRecord> findByCompletedFalse();
    List<MasterRecord> findTop3ByOrderByBudgetDesc();
    List<MasterRecord> findByProjectNameContainingIgnoreCase(String keyword);

    // @Query Methods
    @Query("FROM MasterRecord m WHERE m.category = :category")
    List<MasterRecord> getByCategory(String category);

    @Query("FROM MasterRecord m WHERE m.available = true")
    List<MasterRecord> getAvailable();

    @Query("FROM MasterRecord m WHERE m.price > :price")
    List<MasterRecord> getCostlierThan(Double price);

    @Query("FROM MasterRecord m ORDER BY m.price DESC")
    List<MasterRecord> getSortedByPrice();

    @Query("SELECT COUNT(m) FROM MasterRecord m WHERE m.available = true")
    Long getAvailableCount();
}