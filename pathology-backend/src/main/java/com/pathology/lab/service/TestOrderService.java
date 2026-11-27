package com.pathology.lab.service;

import com.pathology.lab.dto.OrderRequest;
import com.pathology.lab.dto.OrderResponse;
import com.pathology.lab.entity.OrderStatus;
import com.pathology.lab.entity.PathologyTest;
import com.pathology.lab.entity.TestOrder;
import com.pathology.lab.exception.ResourceNotFoundException;
import com.pathology.lab.repository.PathologyTestRepository;
import com.pathology.lab.repository.TestOrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TestOrderService {

    private final TestOrderRepository orderRepository;
    private final PathologyTestRepository testRepository;

    public TestOrderService(TestOrderRepository orderRepository,
                            PathologyTestRepository testRepository) {
        this.orderRepository = orderRepository;
        this.testRepository = testRepository;
    }

    /**
     * Create a new order:
     *  - orderDate = today
     *  - status = PENDING
     *  - orderNumber = ORD-yyyyMMdd-0001 (sequential per day)
     */
    public OrderResponse createOrder(OrderRequest request) {
        PathologyTest test = testRepository.findById(request.getTestId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Test not found with id " + request.getTestId()));

        LocalDate today = LocalDate.now();
        long todayCount = orderRepository.countByOrderDate(today);
        String orderNumber = String.format("ORD-%s-%04d",
                today.format(DateTimeFormatter.ofPattern("yyyyMMdd")),
                todayCount + 1);

        TestOrder order = new TestOrder();
        order.setOrderNumber(orderNumber);
        order.setPatientName(request.getPatientName());
        order.setPhone(request.getPhone());
        order.setTest(test);
        order.setOrderDate(today);
        order.setStatus(OrderStatus.PENDING);

        TestOrder saved = orderRepository.save(order);
        return toResponse(saved);
    }

    /** List all orders created today. */
    public List<OrderResponse> listToday() {
        return orderRepository.findByOrderDate(LocalDate.now())
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ---- Helper ----

    private OrderResponse toResponse(TestOrder order) {
        OrderResponse res = new OrderResponse();
        res.setId(order.getId());
        res.setOrderNumber(order.getOrderNumber());
        res.setPatientName(order.getPatientName());
        res.setPhone(order.getPhone());
        res.setTestName(order.getTest().getName());
        res.setTestCode(order.getTest().getCode());
        res.setOrderDate(order.getOrderDate());
        res.setStatus(order.getStatus().name());
        return res;
    }
}
