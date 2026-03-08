package entite;

public class Etudiant extends Personne{
    private String matricule;

    public Etudiant(String n,String prenom,int age,String codeId,String matricule){
        super(n,prenom,age,codeId);
        this.matricule=matricule;
    }
    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    @Override
    public void parler() {
        IO.println("Etudiant parle en terme de scolarite");
    }

    @Override
    public String toString() {
      return "Etudiant{Matricule : "+matricule+" "+super.toString()+"}";
    }
}
