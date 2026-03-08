package repository;

import entite.Etudiant;
import entite.Professeur;

public interface IGestionScool {
    void ajoutEtudiant(Etudiant e);
    Etudiant scanEtudiant();
    void ajoutProfesseur(Professeur p);
    Professeur scanProfesseur();
    void afficherPersonne();
    int menu();
}
