package com.vit.result.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public class ResultRequest {

    @NotBlank
    private String rollNo;

    @NotBlank
    private String studentName;

    @NotBlank
    private String branch;

    @NotNull
    @Min(1)
    @Max(10)
    private Integer semester;

    @NotBlank
    private String academicYear;

    @NotNull
    @Size(min = 4, max = 4)
    @Valid
    private List<SubjectRequest> subjects;

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public List<SubjectRequest> getSubjects() { return subjects; }
    public void setSubjects(List<SubjectRequest> subjects) { this.subjects = subjects; }
}
