package mediatheque.model;

// Partie I et Partie VI : Classe Livre qui herite de Document avec extends
public class Livre extends Document {
    private String auteur;
    private int nombrePages;

    public Livre(int code, String titre, int anneePublication, String auteur, int nombrePages) {
        // Partie VI : Appel du constructeur de la classe mere avec super
        super(code, titre, anneePublication);
        this.auteur = estTexteValide(auteur) ? auteur.trim() : "";
        if (nombrePages > 0) {
            this.nombrePages = nombrePages;
        }
    }

    public String getAuteur() {
        return auteur;
    }

    public int getNombrePages() {
        return nombrePages;
    }

    public void setAuteur(String auteur) {
        if (estTexteValide(auteur)) {
            this.auteur = auteur.trim();
        }
    }

    // Partie III : Validation pour empecher un nombre de pages negatif ou nul
    public void setNombrePages(int nombrePages) {
        if (nombrePages > 0) {
            this.nombrePages = nombrePages;
        }
    }

    // Partie II : Tentative de redefinition de la methode final getCode
    // public int getCode() { return 0; }
    // Observation : Erreur de compilation car une methode final ne peut pas etre redefinie

    // Partie VI et Partie VII : Redefinition de afficherDetails pour le polymorphisme
    @Override
    public void afficherDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Livre : " + super.toString() + ", auteur : " + auteur + ", " + nombrePages + " pages";
    }
}
