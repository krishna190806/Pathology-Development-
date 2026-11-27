package com.pathology.lab.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Represents a patient's order for a specific lab test.
 * Each order references exactly one PathologyTest (Many-to-One).
 */
@Entity
@Table(name = "test_orders")
public class TestOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Unique auto-generated order number, e.g. ORD-20261127-0001. */
    @Column(unique = true, nullable = false)
    private String orderNumber;

    private String patientName;

    private String phone;

    /**
     * Many orders can reference the same PathologyTest.
     * LAZY fetch avoids loading the full test entity on every order query.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_id")
    private PathologyTest test;

    private LocalDate orderDate;

    /** Status stored as its String name ("PENDING" / "COMPLETED") in the DB column. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    // ---- Getters & Setters ----

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public PathologyTest getTest() { return test; }
    public void setTest(PathologyTest test) { this.test = test; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
