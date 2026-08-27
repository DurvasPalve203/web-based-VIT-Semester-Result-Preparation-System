package com.vit.result.service;

import com.vit.result.dto.ResultRequest;
import com.vit.result.dto.SubjectRequest;
import com.vit.result.entity.SemesterResult;
import com.vit.result.entity.SubjectMark;
import com.vit.result.repository.SemesterResultRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class ResultService {

    private final SemesterResultRepository repository;

    public ResultService(SemesterResultRepository repository) {
        this.repository = repository;
    }

    public SemesterResult calculateAndSave(ResultRequest request) {
        SemesterResult result = new SemesterResult();
        result.setRollNo(request.getRollNo().trim());
        result.setStudentName(request.getStudentName().trim());
        result.setBranch(request.getBranch().trim());
        result.setSemester(request.getSemester());
        result.setAcademicYear(request.getAcademicYear().trim());

        BigDecimal total = BigDecimal.ZERO;
        BigDecimal weightedGradePoints = BigDecimal.ZERO;
        int totalCredits = 0;

        for (SubjectRequest s : request.getSubjects()) {
            BigDecimal finalMarks = s.getMseMarks().add(s.getEseMarks());
            Grade grade = gradeFor(finalMarks);

            SubjectMark subject = new SubjectMark();
            subject.setSubjectCode(s.getSubjectCode().trim().toUpperCase());
            subject.setSubjectName(s.getSubjectName().trim());
            subject.setCredits(s.getCredits());
            subject.setMseMarks(s.getMseMarks());
            subject.setEseMarks(s.getEseMarks());
            subject.setFinalMarks(finalMarks);
            subject.setGrade(grade.name());
            subject.setGradePoint(grade.point());

            result.addSubject(subject);

            total = total.add(finalMarks);
            weightedGradePoints = weightedGradePoints
                    .add(grade.point().multiply(BigDecimal.valueOf(s.getCredits())));
            totalCredits += s.getCredits();
        }

        BigDecimal percentage = total.divide(BigDecimal.valueOf(request.getSubjects().size()), 2, RoundingMode.HALF_UP);
        BigDecimal sgpa = weightedGradePoints
                .divide(BigDecimal.valueOf(totalCredits), 2, RoundingMode.HALF_UP);

        result.setTotalMarks(total);
        result.setPercentage(percentage);
        result.setSgpa(sgpa);

        return repository.save(result);
    }

    public List<SemesterResult> findByRollNo(String rollNo) {
        return repository.findByRollNoIgnoreCaseOrderByIdDesc(rollNo);
    }

    public SemesterResult findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Result not found"));
    }

    private Grade gradeFor(BigDecimal marks) {
        double m = marks.doubleValue();

        if (m >= 90) return new Grade("S", BigDecimal.TEN);
        if (m >= 80) return new Grade("A", BigDecimal.valueOf(9));
        if (m >= 70) return new Grade("B", BigDecimal.valueOf(8));
        if (m >= 60) return new Grade("C", BigDecimal.valueOf(7));
        if (m >= 50) return new Grade("D", BigDecimal.valueOf(6));
        if (m >= 40) return new Grade("E", BigDecimal.valueOf(5));
        return new Grade("F", BigDecimal.ZERO);
    }

    private record Grade(String name, BigDecimal point) {}
}
