package mediatheque.model;

// Partie I et Partie VI : Classe Enseignant qui herite de Adherent
public class Enseignant extends Adherent {
    public Enseignant(int id, String nom, String prenom, String email) {
        super(id, nom, prenom, email);
    }

    @Override
    public String toString() {
        return "Enseignant : " + super.toString();
    }
}
