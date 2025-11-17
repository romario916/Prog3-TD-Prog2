package com.example;

public class Course {
    int id;
     String label;
     int credits;
     Teacher teacher;

    //constructeur

    public Course(int credits, String label, int id, Teacher teacher) {
        this.credits = credits;
        this.id = id;
        this.label = label;
        this.teacher = teacher;
    }

    //getters

    public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public int getCredits() {
        return credits;
    }

    public Teacher getTeacher() {
        return teacher;
    }
    

    //toString
    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", label='" + label + '\'' +
                ", credits=" + credits +
                ", teacher=" + teacher +
                '}';
    }
}
