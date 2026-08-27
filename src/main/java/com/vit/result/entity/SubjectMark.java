package com.vit.result.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "subject_marks")
public class SubjectMark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String subjectCode;

    @Column(nullable = false, length = 100)
    private String subjectName;

    @Column(nullable = false)
    private Integer credits;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal mseMarks;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal eseMarks;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal finalMarks;

    @Column(nullable = false, length = 3)
    private String grade;

    @Column(nullable = false, precision = 4, scale = 2)
    private BigDecimal gradePoint;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "result_id", nullable = false)
    private SemesterResult semesterResult;

    public Long getId() { return id; }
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
    public BigDecimal getFinalMarks() { return finalMarks; }
    public void setFinalMarks(BigDecimal finalMarks) { this.finalMarks = finalMarks; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public BigDecimal getGradePoint() { return gradePoint; }
    public void setGradePoint(BigDecimal gradePoint) { this.gradePoint = gradePoint; }
    public SemesterResult getSemesterResult() { return semesterResult; }
    public void setSemesterResult(SemesterResult semesterResult) { this.semesterResult = semesterResult; }
}
