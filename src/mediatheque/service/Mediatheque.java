package mediatheque.service;

import java.util.ArrayList;
import mediatheque.model.Adherent;
import mediatheque.model.Document;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.util.Empruntable;

// Partie I : Classe responsable de la gestion de la mediatheque
public class Mediatheque {
    // Partie II : Attribut statique affiche directement via la classe sans creer d'objet supplementaire
    public static final String nomMediatheque = "Mediatheque Universitaire";

    // Partie VI : Collection de type Document contenant des objets Livre et Revue
    private final ArrayList<Document> documents = new ArrayList<>();
    private final ArrayList<Adherent> adherents = new ArrayList<>();

    private static int totalDocuments = 0;
    private static int totalLivres = 0;
    private static int totalRevues = 0;
    private static int totalAdherents = 0;

    public void ajouterDocument(Document d) {
        // Partie VI : La methode contains utilise equals de Document pour comparer deux documents par leur code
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

    // Partie IV : Cycle de vie des objets et Garbage Collector
    // Quand on supprime un document de la liste et qu'on annule sa reference avec null l'objet devient inaccessible
    // Role du Garbage Collector : il libere automatiquement la memoire des objets devenus inaccessibles
    // System.gc() envoie une demande a la JVM pour lancer le Garbage Collector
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

    // Partie III : Surcharge de methodes et difference avec la redefinition
    // La surcharge consiste a definir plusieurs methodes de meme nom avec des parametres differents dans la meme classe
    // La redefinition consiste pour une classe fille a reecrire une methode de la classe mere avec exactement la meme signature
    public Document rechercherDocument(int code) {
        for (Document d : documents) {
            if (d.getCode() == code) {
                return d;
            }
        }
        // Partie IV : Retourne null si le document n'existe pas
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

    // Partie IV : Verifie l'existence d'un document avant de l'emprunter
    public boolean documentExiste(int code) {
        return rechercherDocument(code) != null;
    }

    // Partie VII : Verifie si un objet de type Empruntable peut etre emprunte
    public boolean peutEtreEmprunte(Empruntable empruntable) {
        return empruntable != null && empruntable.estDisponible();
    }

    // Partie VIII : Classe interne locale Verification dans la methode verifierDisponibilite
    // Portee et acces aux variables locales :
    // Une classe locale n'est visible que dans la methode ou elle est declaree
    // Elle ne peut acceder qu'aux variables locales declarees final ou effectivement final c'est a dire jamais modifiees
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

    // Partie VI : Role du polymorphisme
    // Chaque element est manipule via une reference Document mais Java appelle automatiquement la methode afficherDetails de sa classe reelle Livre ou Revue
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

    // Partie VIII : Classe imbriquee statique Statistiques
    // Difference avec une classe interne non statique :
    // Une classe interne non statique necessite une instance de la classe externe et accede a tous ses attributs
    // Une classe imbriquee statique s'instancie sans creer d'objet Mediatheque et n'accede qu'aux membres statiques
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
