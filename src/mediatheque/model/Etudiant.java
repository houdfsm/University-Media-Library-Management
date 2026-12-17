package mediatheque.model;

/**
 * Partie I & Partie VI : Classe representant un etudiant, heritant de Adherent.
 */
public class Etudiant extends Adherent {
    public Etudiant(int id, String nom, String prenom, String email) {
        super(id, nom, prenom, email);
    }

    @Override
    public String toString() {
        return "Etudiant : " + super.toString();
    }
}
