package mediatheque.model;

/**
 * Partie I & Partie VI : Classe representant un livre, heritant de Document (extends).
 */
public class Livre extends Document {
    private String auteur;
    private int nombrePages;

    public Livre(int code, String titre, int anneePublication, String auteur, int nombrePages) {
        // Partie VI Q3 : Appel du constructeur de la classe mere avec super.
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

    // Partie III Q4 : Validation pour empecher un nombre de pages negatif ou nul.
    public void setNombrePages(int nombrePages) {
        if (nombrePages > 0) {
            this.nombrePages = nombrePages;
        }
    }

    // Partie II Q5 (mot-cle final) : Tentative de redefinition de la methode final getCode() :
    // @Override
    // public int getCode() { return 0; }
    // Observation : Erreur de compilation ("getCode() in Livre cannot override getCode() in Document;
    // overridden method is final"). Une methode final ne peut pas etre redefinie dans une sous-classe.

    // Partie VI & VII : Redefinition de afficherDetails() pour le polymorphisme.
    @Override
    public void afficherDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Livre : " + super.toString() + ", auteur : " + auteur + ", " + nombrePages + " pages";
    }
}
