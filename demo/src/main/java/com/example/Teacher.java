package com.example;

import java.time.LocalDate;

public class Teacher extends Person{
   String specialite;
  
  //constructeur

    public Teacher(String specialite, LocalDate dateNaissance, String email, int id, String nom, String prenom, String telephone) {
        super(dateNaissance, email, id, nom, prenom, telephone);
        this.specialite = specialite;
    }

    

    //getters
    public String getSpecialite() {
        return specialite;
        
}
//toString
   @Override
    public String toString() {
        return "Teacher{" +
                "specialite='" + specialite + '\'' +
                ", id=" + getId() +
                ", nom='" + getNom() + '\'' +
                ", prenom='" + getPrenom() + '\'' +
                ", dateNaissance=" + getDateNaissance() +
                ", email='" + getEmail() + '\'' +
                '}';
    }
}

