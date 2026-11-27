package com.pathology.lab.controller;

import com.pathology.lab.dto.TestRequest;
import com.pathology.lab.entity.PathologyTest;
import com.pathology.lab.service.PathologyTestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
public class PathologyTestController {

    private final PathologyTestService testService;

    public PathologyTestController(PathologyTestService testService) {
        this.testService = testService;
    }

    /** POST /api/tests — add a new test to the catalogue. */
    @PostMapping
    public ResponseEntity<PathologyTest> addTest(@Valid @RequestBody TestRequest request) {
        PathologyTest saved = testService.addTest(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /** GET /api/tests — list all tests, or search by name if ?name= is provided. */
    @GetMapping
    public ResponseEntity<List<PathologyTest>> getTests(
            @RequestParam(required = false) String name) {
        List<PathologyTest> tests = (name != null && !name.isBlank())
                ? testService.searchByName(name)
                : testService.listAll();
        return ResponseEntity.ok(tests);
    }
}
