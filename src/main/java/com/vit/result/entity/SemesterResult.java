package com.vit.result.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "semester_results")
public class SemesterResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String rollNo;

    @Column(nullable = false, length = 100)
    private String studentName;

    @Column(nullable = false, length = 80)
    private String branch;

    @Column(nullable = false)
    private Integer semester;

    @Column(nullable = false, length = 30)
    private String academicYear;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal totalMarks;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal percentage;

    @Column(nullable = false, precision = 4, scale = 2)
    private BigDecimal sgpa;

    @OneToMany(mappedBy = "semesterResult", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SubjectMark> subjects = new ArrayList<>();

    public void addSubject(SubjectMark subject) {
        subjects.add(subject);
        subject.setSemesterResult(this);
    }

    public Long getId() { return id; }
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
    public BigDecimal getTotalMarks() { return totalMarks; }
    public void setTotalMarks(BigDecimal totalMarks) { this.totalMarks = totalMarks; }
    public BigDecimal getPercentage() { return percentage; }
    public void setPercentage(BigDecimal percentage) { this.percentage = percentage; }
    public BigDecimal getSgpa() { return sgpa; }
    public void setSgpa(BigDecimal sgpa) { this.sgpa = sgpa; }
    public List<SubjectMark> getSubjects() { return subjects; }
    public void setSubjects(List<SubjectMark> subjects) { this.subjects = subjects; }
}
