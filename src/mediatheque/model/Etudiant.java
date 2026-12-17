package mediatheque.model;

// Partie I et Partie VI : Classe Etudiant qui herite de Adherent
public class Etudiant extends Adherent {
    public Etudiant(int id, String nom, String prenom, String email) {
        super(id, nom, prenom, email);
    }

    @Override
    public String toString() {
        return "Etudiant : " + super.toString();
    }
}
