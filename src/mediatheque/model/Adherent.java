package mediatheque.model;

/**
 * Partie I & Partie VI : Classe mere representant un adherent de la mediatheque.
 */
public class Adherent {
    private final int id;
    private String nom;
    private String prenom;
    private String email;

    public Adherent(int id, String nom, String prenom, String email) {
        this.id = id;
        this.nom = estTexteValide(nom) ? nom.trim() : "";
        this.prenom = estTexteValide(prenom) ? prenom.trim() : "";
        this.email = estEmailValide(email) ? email.trim() : "";
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setNom(String nom) {
        if (estTexteValide(nom)) {
            this.nom = nom.trim();
        }
    }

    public void setPrenom(String prenom) {
        if (estTexteValide(prenom)) {
            this.prenom = prenom.trim();
        }
    }

    public void setEmail(String email) {
        if (estEmailValide(email)) {
            this.email = email.trim();
        }
    }

    private static boolean estTexteValide(String texte) {
        return texte != null && !texte.trim().isEmpty();
    }

    public static boolean estEmailValide(String email) {
        if (email == null) {
            return false;
        }
        String nettoye = email.trim();
        int atIndex = nettoye.indexOf('@');
        int dotIndex = nettoye.indexOf('.', atIndex + 1);
        return !nettoye.contains(" ") && atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < nettoye.length() - 1;
    }

    @Override
    public String toString() {
        return id + " - " + nom + " " + prenom + " (" + email + ")";
    }
}
