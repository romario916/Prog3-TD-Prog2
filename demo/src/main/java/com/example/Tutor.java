package com.example;

import java.time.LocalDate;

public class Tutor extends Teacher {

     String relationAvecEtudiant;

    // CONSTRUCTEUR 
    public Tutor(String relationAvecEtudiant, String specialite,
                 LocalDate dateNaissance, String email, int id,
                 String nom, String prenom, String telephone) {

        super(specialite, dateNaissance, email, id, nom, prenom, telephone);
        this.relationAvecEtudiant = relationAvecEtudiant;
    }

    public String getRelationAvecEtudiant() {
        return relationAvecEtudiant;
    }

    @Override
    public String toString() {
        return "Tutor{" +
                "relation='" + relationAvecEtudiant + '\'' +
                ", specialite='" + getSpecialite() + '\'' +
                ", nom='" + getNom() + '\'' +
                ", id=" + getId() +
                '}';
    }
}