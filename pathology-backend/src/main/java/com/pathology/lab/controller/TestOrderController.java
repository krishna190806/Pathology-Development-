package com.pathology.lab.controller;

import com.pathology.lab.dto.OrderRequest;
import com.pathology.lab.dto.OrderResponse;
import com.pathology.lab.dto.ResultRequest;
import com.pathology.lab.dto.ResultResponse;
import com.pathology.lab.service.TestOrderService;
import com.pathology.lab.service.TestResultService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class TestOrderController {

    private final TestOrderService orderService;
    private final TestResultService resultService;

    public TestOrderController(TestOrderService orderService,
                               TestResultService resultService) {
        this.orderService = orderService;
        this.resultService = resultService;
    }

    /** POST /api/orders — create a new test order. */
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest request) {
        OrderResponse created = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** GET /api/orders/today — list all orders placed today. */
    @GetMapping("/today")
    public ResponseEntity<List<OrderResponse>> todayOrders() {
        return ResponseEntity.ok(orderService.listToday());
    }

    /** POST /api/orders/{id}/result — submit a result for an order. */
    @PostMapping("/{id}/result")
    public ResponseEntity<ResultResponse> addResult(
            @PathVariable Long id,
            @Valid @RequestBody ResultRequest request) {
        ResultResponse saved = resultService.saveResult(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /** GET /api/orders/{id}/result — get result for an order. */
    @GetMapping("/{id}/result")
    public ResponseEntity<ResultResponse> getResult(@PathVariable Long id) {
        return ResponseEntity.ok(resultService.getResult(id));
    }
}
