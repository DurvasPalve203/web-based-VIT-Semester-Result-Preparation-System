package com.vit.result.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class SubjectRequest {

    @NotBlank
    private String subjectCode;

    @NotBlank
    private String subjectName;

    @NotNull
    @Min(1)
    @Max(10)
    private Integer credits;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("30.0")
    private BigDecimal mseMarks;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("70.0")
    private BigDecimal eseMarks;

    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    public BigDecimal getMseMarks() { return mseMarks; }
    public void setMseMarks(BigDecimal mseMarks) { this.mseMarks = mseMarks; }
    public BigDecimal getEseMarks() { return eseMarks; }
    public void setEseMarks(BigDecimal eseMarks) { this.eseMarks = eseMarks; }
}
