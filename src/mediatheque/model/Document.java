package mediatheque.model;

import java.util.ArrayList;
import mediatheque.util.Empruntable;

/**
 * Partie I (Q4-Q6) : Classe de base representant un document de la mediatheque.
 * Partie VII : Classe convertie en classe abstraite (abstract) car un document
 * represente un concept general et ne doit pas etre instancie directement sans
 * preciser s'il s'agit d'un Livre ou d'une Revue.
 *
 * Difference entre heritage de classe (extends) et implementation d'interface (implements) :
 * - L'heritage de classe (extends) permet a une classe fille d'heriter des attributs et
 *   methodes d'une seule classe mere (heritage simple en Java, relation "est un").
 * - L'implementation d'interface (implements) oblige la classe a fournir le corps des
 *   methodes d'un contrat (une classe peut implementer plusieurs interfaces).
 */
public abstract class Document implements Empruntable {
    // Partie VII Q4-Q5 : Tentative d'instanciation directe de Document :
    // Document d = new Document(1, "Test", 2024);
    // Resultat : Erreur de compilation ("Document is abstract; cannot be instantiated"),
    // car une classe abstraite ne peut pas etre instanciee directement.

    // Partie II : Le mot-cle final empeche la modification de code apres son initialisation.
    // Partie III (Q1-Q2) : Attributs declares private pour proteger les donnees internes (encapsulation).
    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible;

    // Partie II (Q1-Q2) : Attribut statique partage par toutes les instances pour compter les documents crees.
    private static int nbDocuments = 0;

    // Partie VIII : Liste des operations effectuees sur ce document (utilisee par la classe interne Historique).
    private final ArrayList<String> operations = new ArrayList<>();

    // Partie III : Constructeur principal (surcharge de constructeurs).
    public Document(int code, String titre, int anneePublication, boolean disponible) {
        this.code = code;
        this.titre = estTexteValide(titre) ? titre.trim() : "";
        this.anneePublication = estAnneeValide(anneePublication) ? anneePublication : 2026;
        this.disponible = disponible;
        // Partie II Q2 : Incrementation du compteur a chaque creation d'un document.
        nbDocuments++;
        operations.add("Document enregistre (code=" + code + ")");
    }

    // Partie III : Second constructeur surcharge avec disponibilite initialisee a true par defaut.
    public Document(int code, String titre, int anneePublication) {
        this(code, titre, anneePublication, true);
    }

    /*
     * Partie III Q5 : Utilisation des modificateurs d'acces :
     * - private : accessible uniquement dans la classe courante (attributs internes).
     * - protected : accessible dans le meme package et dans les classes derivees (methodes utilitaires d'heritage).
     * - public : accessible depuis toute l'application (constructeurs, accesseurs, methodes de service).
     */
    protected static boolean estTexteValide(String texte) {
        return texte != null && !texte.trim().isEmpty();
    }

    private static boolean estAnneeValide(int annee) {
        return annee > 0 && annee <= 2026;
    }

    // Partie II Q5 (mot-cle final) : Methode declaree final pour interdire sa redefinition dans les sous-classes.
    public final int getCode() {
        return code;
    }

    public String getTitre() {
        return titre;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setTitre(String titre) {
        if (estTexteValide(titre)) {
            this.titre = titre.trim();
        }
    }

    // Partie III Q4 : Validation dans le setter pour empecher une annee invalide.
    public void setAnneePublication(int anneePublication) {
        if (estAnneeValide(anneePublication)) {
            this.anneePublication = anneePublication;
        }
    }

    // Partie VII : Implementation des methodes de l'interface Empruntable.
    @Override
    public void emprunter() {
        if (disponible) {
            disponible = false;
            operations.add("Document emprunte");
        }
    }

    @Override
    public void retourner() {
        if (!disponible) {
            disponible = true;
            operations.add("Document retourne");
        }
    }

    @Override
    public boolean estDisponible() {
        return disponible;
    }

    // Partie VII Q2 : Methode abstraite que chaque sous-classe (Livre, Revue) doit redefinir.
    public abstract void afficherDetails();

    // Partie II Q3 : Methode statique affichant le nombre total de documents crees.
    public static void afficherNombreDocuments() {
        System.out.println("Nombre total de documents crees (Document.nbDocuments) : " + nbDocuments);
    }

    /*
     * Partie VI (Classe Object) :
     * - toString() : heritee de Object, retourne une representation textuelle lisible de l'objet.
     * - equals(Object) : heritee de Object, permet de comparer deux objets selon leur contenu logique
     *   (ici le code d'identification unique) plutot que leurs adresses memoire.
     */
    @Override
    public String toString() {
        return code + " - " + titre + " (" + anneePublication + ") - "
                + (disponible ? "disponible" : "emprunte");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Document)) {
            return false;
        }
        Document other = (Document) obj;
        return code == other.code;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(code);
    }

    /**
     * Partie VIII : Classe interne non statique Historique.
     * Relation entre la classe interne et la classe externe :
     * Une classe interne non statique est liee a une instance precise de la classe externe (Document).
     * Elle possede un acces direct a tous les membres de cette instance, y compris les attributs private
     * (code, titre, disponible, operations), et s'instancie a partir d'un objet Document (doc.new Historique()).
     */
    public class Historique {
        public void afficherHistorique() {
            System.out.println("Historique du document [" + code + " - " + titre + "] (statut actuel : "
                    + (disponible ? "disponible" : "emprunte") + ") :");
            for (String op : operations) {
                System.out.println("  - " + op);
            }
        }
    }
}
