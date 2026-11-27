package com.pathology.lab.repository;

import com.pathology.lab.entity.PathologyTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PathologyTestRepository extends JpaRepository<PathologyTest, Long> {

    List<PathologyTest> findByNameContainingIgnoreCase(String name);

    boolean existsByCode(String code);
}
