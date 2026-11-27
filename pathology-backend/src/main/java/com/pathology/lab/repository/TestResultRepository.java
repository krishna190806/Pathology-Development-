package com.pathology.lab.repository;

import com.pathology.lab.entity.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {

    Optional<TestResult> findByOrderId(Long orderId);

    boolean existsByOrderId(Long orderId);
}
