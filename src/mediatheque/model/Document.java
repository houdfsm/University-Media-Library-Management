package mediatheque.model;

import java.util.ArrayList;
import mediatheque.util.Empruntable;

// Partie I : Classe de base representant un document de la mediatheque
// Partie VII : Classe rendue abstraite car un document est un concept general
// Difference entre heritage et interface :
// L'heritage avec extends permet d'heriter d'une seule classe mere pour partager code et attributs
// L'implementation avec implements oblige la classe a definir les methodes d'un contrat et une classe peut en implementer plusieurs
public abstract class Document implements Empruntable {
    // Partie VII : Tentative d'instanciation directe de Document
    // Document d = new Document(1, "Test", 2024);
    // Resultat : Erreur de compilation car une classe abstraite ne peut pas etre instanciee directement

    // Partie II : Le mot cle final empeche la modification du code apres son initialisation
    // Partie III : Les attributs sont declares private pour proteger les donnees internes
    private final int code;
    private String titre;
    private int anneePublication;
    private boolean disponible;

    // Partie II : Attribut de classe pour compter le nombre total de documents crees
    private static int nbDocuments = 0;

    // Partie VIII : Liste des operations associees au document pour la classe interne Historique
    private final ArrayList<String> operations = new ArrayList<>();

    // Partie III : Surcharge des constructeurs pour initialiser un document de plusieurs facons
    public Document(int code, String titre, int anneePublication, boolean disponible) {
        this.code = code;
        this.titre = estTexteValide(titre) ? titre.trim() : "";
        this.anneePublication = estAnneeValide(anneePublication) ? anneePublication : 2026;
        this.disponible = disponible;
        // Partie II : Incrementation du compteur a chaque creation d'un document
        nbDocuments++;
        operations.add("Document enregistre (code " + code + ")");
    }

    public Document(int code, String titre, int anneePublication) {
        this(code, titre, anneePublication, true);
    }

    // Partie III : Utilisation des modificateurs d'acces
    // private limite l'acces a la classe elle meme pour proteger les attributs
    // protected autorise l'acces dans le meme package et dans les classes derivees
    // public rend les methodes et constructeurs accessibles dans toute l'application
    protected static boolean estTexteValide(String texte) {
        return texte != null && !texte.trim().isEmpty();
    }

    private static boolean estAnneeValide(int annee) {
        return annee > 0 && annee <= 2026;
    }

    // Partie II : Methode final qui ne peut pas etre redefinie dans une classe derivee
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

    // Partie III : Validation de la valeur dans le setter pour refuser une annee invalide
    public void setAnneePublication(int anneePublication) {
        if (estAnneeValide(anneePublication)) {
            this.anneePublication = anneePublication;
        }
    }

    // Partie VII : Implementation des methodes de l'interface Empruntable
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

    // Partie VII : Methode abstraite redefinie dans Livre et Revue
    public abstract void afficherDetails();

    // Partie II : Methode statique pour afficher le nombre total de documents
    public static void afficherNombreDocuments() {
        System.out.println("Nombre total de documents crees : " + nbDocuments);
    }

    // Partie VI : Role des methodes toString et equals heritees de Object
    // toString retourne une description textuelle lisible de l'objet
    // equals permet de comparer deux documents par leur contenu logique ici le code plutot que par leur adresse memoire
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

    // Partie VIII : Classe interne non statique Historique
    // Relation entre classe interne et classe externe :
    // Une classe interne non statique depend d'une instance de Document et accede directement a ses attributs prives
    public class Historique {
        public void afficherHistorique() {
            System.out.println("Historique du document " + code + " - " + titre + " (statut actuel : "
                    + (disponible ? "disponible" : "emprunte") + ") :");
            for (String op : operations) {
                System.out.println("  " + op);
            }
        }
    }
}
