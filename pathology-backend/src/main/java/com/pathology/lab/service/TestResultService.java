package com.pathology.lab.service;

import com.pathology.lab.dto.ResultRequest;
import com.pathology.lab.dto.ResultResponse;
import com.pathology.lab.entity.OrderStatus;
import com.pathology.lab.entity.TestOrder;
import com.pathology.lab.entity.TestResult;
import com.pathology.lab.exception.DuplicateResourceException;
import com.pathology.lab.exception.ResourceNotFoundException;
import com.pathology.lab.repository.TestOrderRepository;
import com.pathology.lab.repository.TestResultRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TestResultService {

    private final TestResultRepository resultRepository;
    private final TestOrderRepository orderRepository;

    public TestResultService(TestResultRepository resultRepository,
                             TestOrderRepository orderRepository) {
        this.resultRepository = resultRepository;
        this.orderRepository = orderRepository;
    }

    /**
     * Save a result for the given order:
     *  1. Order must exist.
     *  2. No existing result for this order.
     *  3. Set order status to COMPLETED, record completedAt = now.
     * All within a single transaction.
     */
    @Transactional
    public ResultResponse saveResult(Long orderId, ResultRequest request) {
        TestOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id " + orderId));

        if (resultRepository.existsByOrderId(orderId)) {
            throw new DuplicateResourceException(
                    "Result already exists for order id " + orderId);
        }

        // Create result
        TestResult result = new TestResult();
        result.setOrder(order);
        result.setResultValue(request.getResultValue());
        result.setTechnicianNotes(request.getTechnicianNotes());
        result.setCompletedAt(LocalDateTime.now());

        // Mark order as completed
        order.setStatus(OrderStatus.COMPLETED);
        orderRepository.save(order);

        TestResult saved = resultRepository.save(result);
        return toResponse(saved);
    }

    /** Retrieve result by order id. */
    public ResultResponse getResult(Long orderId) {
        TestResult result = resultRepository.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Result not found for order id " + orderId));
        return toResponse(result);
    }

    // ---- Helper ----

    private ResultResponse toResponse(TestResult result) {
        ResultResponse res = new ResultResponse();
        res.setId(result.getId());
        res.setOrderId(result.getOrder().getId());
        res.setOrderNumber(result.getOrder().getOrderNumber());
        res.setPatientName(result.getOrder().getPatientName());
        res.setTestName(result.getOrder().getTest().getName());
        res.setResultValue(result.getResultValue());
        res.setTechnicianNotes(result.getTechnicianNotes());
        res.setCompletedAt(result.getCompletedAt());
        return res;
    }
}
