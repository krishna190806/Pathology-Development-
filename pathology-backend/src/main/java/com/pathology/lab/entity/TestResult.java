package com.pathology.lab.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Stores the result of a completed test order.
 * One-to-One with TestOrder — each order has at most one result.
 */
@Entity
@Table(name = "test_results")
public class TestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * One-to-One: a result is uniquely tied to one order.
     * The unique constraint prevents duplicate results for the same order.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", unique = true)
    private TestOrder order;

    private String resultValue;

    @Column(length = 1000)
    private String technicianNotes;

    private LocalDateTime completedAt;

    // ---- Getters & Setters ----

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public TestOrder getOrder() { return order; }
    public void setOrder(TestOrder order) { this.order = order; }

    public String getResultValue() { return resultValue; }
    public void setResultValue(String resultValue) { this.resultValue = resultValue; }

    public String getTechnicianNotes() { return technicianNotes; }
    public void setTechnicianNotes(String technicianNotes) { this.technicianNotes = technicianNotes; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}
