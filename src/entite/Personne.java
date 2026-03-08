package entite;

public abstract class Personne {
    protected String nom;
    protected String prenom;
    protected int age;
    protected String codeIden;

    public abstract void parler();
    public Personne(String nom, String prenom, int age, String codeIden) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.codeIden = codeIden;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCodeIden() {
        return codeIden;
    }

    public void setCodeIden(String codeIden) {
        this.codeIden = codeIden;
    }

    @Override
    public String toString() {
        return "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", age=" + age +
                ", codeIden='" + codeIden + '\'' +
                '}';
    }
}
