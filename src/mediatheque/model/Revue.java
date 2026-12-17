package mediatheque.model;

/**
 * Partie I & Partie VI : Classe representant une revue, heritant de Document (extends).
 */
public class Revue extends Document {
    private int numero;
    private String periodicite;

    public Revue(int code, String titre, int anneePublication, int numero, String periodicite) {
        // Partie VI Q3 : Appel du constructeur de la classe mere avec super.
        super(code, titre, anneePublication);
        if (numero > 0) {
            this.numero = numero;
        }
        this.periodicite = estTexteValide(periodicite) ? periodicite.trim() : "";
    }

    public int getNumero() {
        return numero;
    }

    public String getPeriodicite() {
        return periodicite;
    }

    // Partie III Q4 : Validation pour garantir un numero de revue positif.
    public void setNumero(int numero) {
        if (numero > 0) {
            this.numero = numero;
        }
    }

    public void setPeriodicite(String periodicite) {
        if (estTexteValide(periodicite)) {
            this.periodicite = periodicite.trim();
        }
    }

    // Partie VI & VII : Redefinition de afficherDetails() pour le polymorphisme.
    @Override
    public void afficherDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Revue : " + super.toString() + ", numero " + numero + ", periodicite : " + periodicite;
    }
}
