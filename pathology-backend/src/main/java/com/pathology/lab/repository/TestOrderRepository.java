package com.pathology.lab.repository;

import com.pathology.lab.entity.TestOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TestOrderRepository extends JpaRepository<TestOrder, Long> {

    List<TestOrder> findByOrderDate(LocalDate date);

    long countByOrderDate(LocalDate date);
}
