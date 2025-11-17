package com.example;

import java.time.LocalDate;

public class SimpleTest {
    public static void main(String[] args) {

        // 1. Création du tuteur – ORDRE EXACT DU CONSTRUCTEUR !
        Tutor tuteur = new Tutor(
                "Père",                          // 1. relation
                "Informatique",                  // 2. spécialité (héritée de Teacher)
                LocalDate.of(1980, 1, 1),        // 3. date de naissance
                "papa@univ.mg",                  // 4. email
                999,                             // 5. id
                "Rakoto",                        // 6. nom
                "Papa",                          // 7. prénom
                "034 00 00 000"                  // 8. téléphone ← VIRGULE OBLIGATOIRE ICI !
        );

        // 2. Création de l'étudiant – ordre correct aussi
        Student etudiant = new Student(
                "L3-INFO",                       // groupe
                tuteur,                          // tuteur
                LocalDate.of(2004, 5, 20),       // date naissance étudiant
                "moi@student.mg",                // email étudiant
                12345,                           // matricule
                "Rabe",                          // nom
                "Andry",                         // prénom
                "032 11 22 333"                  // téléphone étudiant
        );

        // 3. Test réussi !
        System.out.println("TOUT FONCTIONNE PARFAITEMENT !");
        System.out.println("Étudiant : " + etudiant.getNom() + " " + etudiant.getPrenom());
        System.out.println("Groupe   : " + etudiant.getGroupe());
        System.out.println("Tuteur   : " + etudiant.getTuteur().getNom() 
                         + " (" + etudiant.getTuteur().getRelationAvecEtudiant() + ")");
    }
}