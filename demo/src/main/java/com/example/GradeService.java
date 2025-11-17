package com.example;

import java.time.Instant;
import java.util.List;

public class GradeService {
    List<Grade> grades;

    public GradeService(List<Grade> grades) {
        this.grades = grades;
    }

    public double getExamGrade(Exam exam, Student student, Instant t) {
        return grades.stream()
                .filter(g -> g.getExam().equals(exam) && g.getStudent().equals(student))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Note non trouvée"))
                .getValueAt(t);
    }

    public double getCourseGrade(Course course, Student student, Instant t) {
        return grades.stream()
                .filter(g -> g.getStudent().equals(student)
                        && g.getExam().getCourse().equals(course))
                .map(g -> g.getValueAt(t) * g.getExam().getCoefficient())
                .reduce(0.0, Double::sum)
                /
                grades.stream()
                        .filter(g -> g.getStudent().equals(student)
                                && g.getExam().getCourse().equals(course))
                        .map(g -> g.getExam().getCoefficient())
                        .reduce(0.0, Double::sum);
    } 
}
