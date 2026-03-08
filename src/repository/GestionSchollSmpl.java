package repository;

import entite.Etudiant;
import entite.Personne;
import entite.Professeur;

import java.util.HashMap;
import java.util.Map;

public class GestionSchollSmpl implements IGestionScool{
    Map<String, Personne> pers = new HashMap<>();
    @Override
    public void ajoutEtudiant(Etudiant e) {
        pers.put(e.getCodeIden(),e);
    }

    @Override
    public Etudiant scanEtudiant() {
        return null;
    }

    @Override
    public void ajoutProfesseur(Professeur p) {
        pers.put(p.getCodeIden(),p);
    }

    @Override
    public Professeur scanProfesseur() {
        return null;
    }

    @Override
    public void afficherPersonne() {
        pers.values().forEach(System.out::println);
    }

    @Override
    public int menu() {
        return 0;
    }
}
