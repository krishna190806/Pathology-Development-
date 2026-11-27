package com.pathology.lab.dto;

import jakarta.validation.constraints.NotBlank;

public class ResultRequest {

    @NotBlank(message = "Result value is required")
    private String resultValue;

    /** Optional technician notes. */
    private String technicianNotes;

    // ---- Getters & Setters ----

    public String getResultValue() { return resultValue; }
    public void setResultValue(String resultValue) { this.resultValue = resultValue; }

    public String getTechnicianNotes() { return technicianNotes; }
    public void setTechnicianNotes(String technicianNotes) { this.technicianNotes = technicianNotes; }
}
