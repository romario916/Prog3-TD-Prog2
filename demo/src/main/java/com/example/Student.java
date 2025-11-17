package com.example;

import java.time.LocalDate;

public class Student extends Person {
     String groupe;
     Tutor tuteur;

    //constructeur

    public Student(String groupe, Tutor tuteur, LocalDate dateNaissance, String email, int id, String nom, String prenom, String telephone) {
        super(dateNaissance, email, id, nom, prenom, telephone);
        this.groupe = groupe;
        this.tuteur = tuteur;
    }
   

    //getters
    public String getGroupe() {
        return groupe;
    }

    public Tutor getTuteur() {
        return tuteur;
    }
//toString
   @Override
    public String toString() {
        return "Student{" +
                "groupe='" + groupe + '\'' +
                ", tuteur=" + tuteur +
                ", id=" + getId() +
                ", nom='" + getNom() + '\'' +
                ", prenom='" + getPrenom() + '\'' +
                ", dateNaissance=" + getDateNaissance() +
                ", email='" + getEmail() + '\'' +
                '}';
    }

}
