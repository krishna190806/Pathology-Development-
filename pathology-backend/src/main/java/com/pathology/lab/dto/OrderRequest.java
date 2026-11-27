package com.pathology.lab.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class OrderRequest {

    @NotBlank(message = "Patient name is required")
    private String patientName;

    @Pattern(regexp = "^\\d{10}$", message = "Phone must be exactly 10 digits")
    private String phone;

    @NotNull(message = "Test ID is required")
    private Long testId;

    // ---- Getters & Setters ----

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Long getTestId() { return testId; }
    public void setTestId(Long testId) { this.testId = testId; }
}
