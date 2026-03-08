import entite.Etudiant;
import entite.GestionISI;
import entite.Personne;
import entite.Professeur;
import repository.GestionSchollSmpl;
import repository.IGestionScool;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    IGestionScool services = new GestionSchollSmpl();
    Etudiant et = new Etudiant("diop","alpha",19,"ce01","m001");
    Professeur p1 = new Professeur("Lo","moussa",29,"ce02",2000000);
    Etudiant e2 = new Etudiant("Mboup","Khoudia",18,"ce03","m002");
    Professeur p2 = new Professeur("Ba","boulaye",39,"ce04",5000000);

    services.ajoutEtudiant(et);
    services.ajoutProfesseur(p1);
    services.ajoutEtudiant(e2);
    services.ajoutProfesseur(p2);
    services.afficherPersonne();
}
