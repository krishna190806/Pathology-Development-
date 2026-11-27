package com.pathology.lab.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Master catalogue of tests the lab can perform.
 */
@Entity
@Table(name = "pathology_tests")
public class PathologyTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    /** Unique short code, e.g. "CBC", "LFT". */
    @Column(unique = true, nullable = false)
    private String code;

    private String sampleType;

    private String normalRange;

    private BigDecimal price;

    // ---- Getters & Setters ----

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getSampleType() { return sampleType; }
    public void setSampleType(String sampleType) { this.sampleType = sampleType; }

    public String getNormalRange() { return normalRange; }
    public void setNormalRange(String normalRange) { this.normalRange = normalRange; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
