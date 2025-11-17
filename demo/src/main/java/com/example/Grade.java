package com.example;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Grade {
     Student student;
     Exam exam;
     List<GradeHistoryEntry> history = new ArrayList<>();

    //constructeur

    public Grade(Student student, Exam exam) {
        this.student = student;
        this.exam = exam;
    }

//getters

    public Student getStudent() {
        return student;
    }

    public Exam getExam() {
        return exam;
    }

    public List<GradeHistoryEntry> getHistory() {
        return history;
    }


    public void updateGrade(double newValue, String motif) {
        GradeHistoryEntry entry = new GradeHistoryEntry(motif, java.time.Instant.now(), newValue);
        history.add(entry);
    }

    public double getValueAt(Instant t) {
        return history.stream()
                .filter(h -> !h.getTimestamp().isAfter(t))
                .reduce((first, second) -> second) // dernier avant t
                .map(GradeHistoryEntry::getValue)
                .orElseThrow(() -> new RuntimeException("Aucune note avant t"));
    }
}
