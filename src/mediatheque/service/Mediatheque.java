package mediatheque.service;

import java.util.ArrayList;
import mediatheque.model.Adherent;
import mediatheque.model.Document;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.util.Empruntable;

/**
 * Partie I, III, IV, VI, VII, VIII : Classe de gestion de la mediatheque.
 */
public class Mediatheque {
    // Partie II Q4-Q5 : Attribut statique accessible directement via Mediatheque.nomMediatheque
    // sans avoir besoin de creer d'objet supplementaire.
    public static final String nomMediatheque = "Mediatheque Universitaire";

    // Partie VI : Collection polymorphe de type Document contenant des objets Livre et Revue.
    private final ArrayList<Document> documents = new ArrayList<>();
    private final ArrayList<Adherent> adherents = new ArrayList<>();

    // Compteurs statiques utilises par la classe imbriquee statique Statistiques.
    private static int totalDocuments = 0;
    private static int totalLivres = 0;
    private static int totalRevues = 0;
    private static int totalAdherents = 0;

    public void ajouterDocument(Document d) {
        // Partie VI : contains() utilise la methode redefinie equals() de Document (comparaison par code).
        if (d != null && !documents.contains(d)) {
            documents.add(d);
            totalDocuments++;
            if (d instanceof Livre) {
                totalLivres++;
            } else if (d instanceof Revue) {
                totalRevues++;
            }
        }
    }

    public void ajouterAdherent(Adherent a) {
        if (a != null && rechercherAdherent(a.getId()) == null) {
            adherents.add(a);
            totalAdherents++;
        }
    }

    /*
     * Partie IV (Cycle de vie des objets et Garbage Collector) :
     * Lorsqu'un document est supprime de la liste, on retire sa reference de la collection
     * puis on annule la reference locale (d = null). L'objet n'etant plus accessible par
     * aucune reference active, il devient eligible au ramasse-miettes (Garbage Collector).
     *
     * Role du Garbage Collector :
     * Il libere automatiquement l'espace memoire occupe dans le tas (heap) par les objets
     * devenus inaccessibles. L'appel a System.gc() est une simple demande adressee a la JVM
     * (sans garantie d'execution immediate).
     */
    public boolean supprimerDocument(int code) {
        Document d = rechercherDocument(code);
        if (d == null) {
            return false;
        }
        documents.remove(d);
        totalDocuments--;
        if (d instanceof Livre) {
            totalLivres--;
        } else if (d instanceof Revue) {
            totalRevues--;
        }
        d = null;
        System.gc();
        return true;
    }

    /*
     * Partie III : Surcharge de methodes (Overloading) vs Redefinition (Overriding) :
     * - Surcharge (Overloading) : definir plusieurs methodes portant le meme nom dans la meme
     *   classe mais avec des listes de parametres differentes (type, nombre ou ordre).
     * - Redefinition (Overriding) : une classe fille redefinit une methode heritee de sa classe
     *   mere avec exactement la meme signature (meme nom et memes parametres).
     */
    public Document rechercherDocument(int code) {
        for (Document d : documents) {
            if (d.getCode() == code) {
                return d;
            }
        }
        // Partie IV Q1 : Retourne null si aucun document ne correspond.
        return null;
    }

    public Document rechercherDocument(String titre) {
        if (titre == null) {
            return null;
        }
        for (Document d : documents) {
            if (d.getTitre().equalsIgnoreCase(titre.trim())) {
                return d;
            }
        }
        return null;
    }

    public Document rechercherDocument(String titre, int anneePublication) {
        if (titre == null) {
            return null;
        }
        for (Document d : documents) {
            if (d.getTitre().equalsIgnoreCase(titre.trim())
                    && d.getAnneePublication() == anneePublication) {
                return d;
            }
        }
        return null;
    }

    // Partie IV Q4 : Verifie l'existence d'un document avant toute tentative d'emprunt.
    public boolean documentExiste(int code) {
        return rechercherDocument(code) != null;
    }

    // Partie VII Q3 : Verifie si un objet Empruntable peut etre emprunte.
    public boolean peutEtreEmprunte(Empruntable empruntable) {
        return empruntable != null && empruntable.estDisponible();
    }

    /*
     * Partie VIII : Classe locale Verification definie a l'interieur de verifierDisponibilite().
     *
     * Portee d'une classe interne locale et conditions d'acces aux variables locales :
     * - Portee : la classe locale n'est visible et utilisable qu'a l'interieur du bloc/methode
     *   ou elle est declaree.
     * - Acces aux variables locales : elle ne peut acceder qu'aux variables locales de la methode
     *   declarees final ou effectivement final (jamais modifiees apres initialisation), car la
     *   classe locale capture une copie de leur valeur.
     */
    public boolean verifierDisponibilite(int code) {
        final Document doc = rechercherDocument(code);
        final String etiquette = "[Verification] ";

        class Verification {
            boolean estDisponible() {
                if (doc == null) {
                    System.out.println(etiquette + "Document introuvable (code " + code + ").");
                    return false;
                }
                boolean dispo = doc.estDisponible();
                System.out.println(etiquette + doc.getTitre() + " : "
                        + (dispo ? "disponible" : "emprunte"));
                return dispo;
            }
        }

        Verification verification = new Verification();
        return verification.estDisponible();
    }

    public Adherent rechercherAdherent(int id) {
        for (Adherent a : adherents) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    public boolean estVideDocuments() {
        return documents.isEmpty();
    }

    public boolean estVideAdherents() {
        return adherents.isEmpty();
    }

    /*
     * Partie VI : Comportement et role du polymorphisme :
     * La collection est de type Document, mais contient des instances de Livre et de Revue.
     * Lors de l'appel d.afficherDetails() via une reference Document, la JVM execute a
     * l'execution (liaison dynamique) la methode redefinie de la classe reelle de chaque objet
     * (Livre ou Revue). Le polymorphisme permet ainsi de traiter uniformement des types differents.
     */
    public void afficherDocuments() {
        if (documents.isEmpty()) {
            System.out.println("Aucun document enregistre.");
            return;
        }
        for (Document d : documents) {
            d.afficherDetails();
        }
    }

    public void afficherAdherents() {
        if (adherents.isEmpty()) {
            System.out.println("Aucun adherent enregistre.");
            return;
        }
        for (Adherent a : adherents) {
            System.out.println(a);
        }
    }

    /**
     * Partie VIII : Classe imbriquee statique Statistiques.
     *
     * Difference entre classe interne non statique et classe imbriquee statique :
     * - Classe interne non statique (ex. Document.Historique) : liee a une instance de la classe
     *   externe, elle accede a tous ses membres (statiques et non statiques) et necessite un objet
     *   externe pour etre instanciee (doc.new Historique()).
     * - Classe imbriquee statique (ex. Mediatheque.Statistiques) : independante de toute instance
     *   de la classe externe, elle n'accede qu'aux membres statiques de celle-ci et s'instancie
     *   directement sans objet externe (new Mediatheque.Statistiques()).
     */
    public static class Statistiques {
        public void afficherNombreTotalDocuments() {
            System.out.println("Total de documents en mediatheque : " + totalDocuments);
        }

        public void afficherNombreLivres() {
            System.out.println("Nombre de livres : " + totalLivres);
        }

        public void afficherNombreRevues() {
            System.out.println("Nombre de revues : " + totalRevues);
        }

        public void afficherNombreAdherents() {
            System.out.println("Total d'adherents : " + totalAdherents);
        }
    }
}
