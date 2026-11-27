package com.pathology.lab.service;

import com.pathology.lab.dto.TestRequest;
import com.pathology.lab.entity.PathologyTest;
import com.pathology.lab.exception.DuplicateResourceException;
import com.pathology.lab.repository.PathologyTestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PathologyTestService {

    private final PathologyTestRepository testRepository;

    public PathologyTestService(PathologyTestRepository testRepository) {
        this.testRepository = testRepository;
    }

    /** Add a new test; reject if the code already exists. */
    public PathologyTest addTest(TestRequest request) {
        if (testRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException(
                    "Test with code '" + request.getCode() + "' already exists");
        }
        PathologyTest test = new PathologyTest();
        test.setName(request.getName());
        test.setCode(request.getCode());
        test.setSampleType(request.getSampleType());
        test.setNormalRange(request.getNormalRange());
        test.setPrice(request.getPrice());
        return testRepository.save(test);
    }

    /** Return all tests. */
    public List<PathologyTest> listAll() {
        return testRepository.findAll();
    }

    /** Search tests by name (case-insensitive contains). */
    public List<PathologyTest> searchByName(String name) {
        return testRepository.findByNameContainingIgnoreCase(name);
    }
}
