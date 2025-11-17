package com.example;

import java.time.Instant;

public class Exam {
    int id;
     String title;
     Course course;
     Instant dateHeure;
     double coefficient;

    //constructeur

    public Exam(double coefficient, Course course, Instant dateHeure, int id, String title) {
        this.coefficient = coefficient;
        this.course = course;
        this.dateHeure = dateHeure;
        this.id = id;
        this.title = title;
    }

    //getters

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Course getCourse() {
        return course;
    }

    public Instant getDateHeure() {
        return dateHeure;
    }

    public double getCoefficient() {
        return coefficient;
    }
}
