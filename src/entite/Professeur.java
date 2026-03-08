package entite;

public class Professeur extends Personne{
    private double salaire;
    public Professeur(String nom, String prenom, int age, String codeIden,double salaire) {
        super(nom, prenom, age, codeIden);
        this.salaire=salaire;
    }

    public double getSalaire() {
        return salaire;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    @Override
    public void parler() {
        IO.println("Prof parle en terme de salaire");
    }

    @Override
    public String toString() {
        return "Professeur{" +
                "salaire=" + salaire+ " "+ super.toString()+"}";
    }
}
