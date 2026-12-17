package mediatheque.application;

import java.io.IOException;
import java.util.Scanner;
import mediatheque.model.Adherent;
import mediatheque.model.Document;
import mediatheque.model.Enseignant;
import mediatheque.model.Etudiant;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.service.Mediatheque;
import mediatheque.service.RegleEmprunt;
import mediatheque.util.ActionDocument;
import mediatheque.util.Empruntable;

/**
 * Partie I (Q1-Q2), Partie V & Projet Final :
 * Classe principale organisee dans le package mediatheque.application du projet GestionMediatheque.
 * Gere le menu interactif, la lecture clavier via Scanner et la validation des entrees.
 */
public class ApplicationMediatheque {
    private static final Scanner sc = new Scanner(System.in);
    private static final Mediatheque m = new Mediatheque();

    public static void main(String[] args) {
        afficherEcranAccueil();

        int choix = 0;
        while (choix != 12) {
            // Partie II Q5 : Affichage d'un attribut statique directement via la classe sans creer d'objet.
            afficherTitreSection(Mediatheque.nomMediatheque);
            afficherMenu();
            // Partie V : Lecture et controle strict du choix utilisateur (entre 1 et 12).
            choix = lireEntierBorne("Votre choix : ", 1, 12);

            switch (choix) {
                case 1:
                    afficherTitreSection("AJOUTER UN LIVRE");
                    ajouterDocument(choix);
                    break;
                case 2:
                    afficherTitreSection("AJOUTER UNE REVUE");
                    ajouterDocument(choix);
                    break;
                case 3:
                    afficherTitreSection("AJOUTER UN ETUDIANT");
                    ajouterAdherent(choix);
                    break;
                case 4:
                    afficherTitreSection("AJOUTER UN ENSEIGNANT");
                    ajouterAdherent(choix);
                    break;
                case 5:
                    afficherTitreSection("LISTE DES DOCUMENTS");
                    afficherTousLesDocuments();
                    break;
                case 6:
                    afficherTitreSection("RECHERCHER UN DOCUMENT");
                    rechercherDocumentMenu();
                    break;
                case 7:
                    afficherTitreSection("EMPRUNTER UN DOCUMENT");
                    emprunterDocument();
                    break;
                case 8:
                    afficherTitreSection("RETOURNER UN DOCUMENT");
                    retournerDocument();
                    break;
                case 9:
                    afficherTitreSection("STATISTIQUES ET ADHERENTS");
                    afficherStatistiquesEtAdherents();
                    break;
                case 10:
                    afficherTitreSection("HISTORIQUE D'UN DOCUMENT");
                    afficherHistoriqueDocument();
                    break;
                case 11:
                    afficherTitreSection("SUPPRIMER UN DOCUMENT");
                    supprimerDocumentMenu();
                    break;
                case 12:
                    effacerEcran();
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
            if (choix != 12) {
                attendreEntree("\nAppuyez sur Entree pour revenir au menu...");
            }
        }
        sc.close();
    }

    private static void afficherTitreSection(String titre) {
        effacerEcran();
        System.out.println("========================================================================");
        System.out.println("  " + titre);
        System.out.println("========================================================================");
    }

    private static void afficherEcranAccueil() {
        if (System.console() != null) {
            effacerEcran();
        }
        System.out.println("========================================================================");
        System.out.println("                    USTHB - FACULTE D'INFORMATIQUE                      ");
        System.out.println("            MODULE POO - PROJET : GESTION D'UNE MEDIATHEQUE             ");
        System.out.println("========================================================================");
        System.out.println();
        System.out.println(" Encadrant : Mme Julia Mejdoubi");
        System.out.println();
        System.out.println(" MEMBRES DU GROUPE :");
        System.out.println(" ----------------------------------------------------------------------");
        System.out.println("  Benazouz      | Sidali");
        System.out.println("  Douifi        | Houssem Eddine");
        System.out.println(" ----------------------------------------------------------------------");
        System.out.println();
        attendreEntree(" Appuyez sur Entree pour lancer l'application...");
    }

    private static void effacerEcran() {
        if (System.console() != null) {
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                try {
                    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } catch (IOException ignored) {
                    // Si cls echoue, la sequence ANSI ci-dessous prend le relais
                }
            }
            // Sequence ANSI : curseur en haut a gauche + effacement de l'ecran et du tampon
            System.out.print("\033[H\033[2J\033[3J");
            System.out.flush();
            return;
        }
        // Dans une console IDE (Eclipse/IntelliJ) sans pseudo-terminal, les lignes precedentes
        // ne peuvent pas etre effacees par System.out : on garde un saut de ligne propre avant le cadre.
        System.out.println();
    }

    private static void attendreEntree(String message) {
        System.out.print(message);
        sc.nextLine();
    }

    private static void afficherMenu() {
        System.out.println("1.  Ajouter un livre          2.  Ajouter une revue");
        System.out.println("3.  Ajouter un etudiant       4.  Ajouter un enseignant");
        System.out.println("5.  Afficher tous documents   6.  Rechercher un document");
        System.out.println("7.  Emprunter un document     8.  Retourner un document");
        System.out.println("9.  Statistiques et adherents 10. Historique d'un document");
        System.out.println("11. Supprimer un document     12. Quitter");
    }

    // Partie V : Gestion des saisies invalides (lettres, chaines vides, nombres hors bornes).
    private static int lireEntierBorne(String message, int min, int max) {
        System.out.print(message);
        String plage = (max == Integer.MAX_VALUE)
                ? "un entier positif (>= " + min + ")"
                : "un entier entre " + min + " et " + max;
        while (true) {
            String saisie = sc.nextLine().trim();
            try {
                int valeur = Integer.parseInt(saisie);
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
                System.out.print("Valeur hors limites. Entrez " + plage + " : ");
            } catch (NumberFormatException e) {
                System.out.print("Entree invalide. Entrez " + plage + " : ");
            }
        }
    }

    private static int lireEntierPositif(String message) {
        return lireEntierBorne(message, 1, Integer.MAX_VALUE);
    }

    private static String lireTexte(String message) {
        System.out.print(message);
        String texte = sc.nextLine().trim();
        while (texte.isEmpty()) {
            System.out.print("Champ obligatoire, veuillez saisir un texte : ");
            texte = sc.nextLine().trim();
        }
        return texte;
    }

    private static String lireEmail(String message) {
        String email = lireTexte(message);
        while (!Adherent.estEmailValide(email)) {
            email = lireTexte("Email invalide (ex: nom@domaine.com), recommencez : ");
        }
        return email;
    }

    private static void ajouterDocument(int choix) {
        int code = lireEntierPositif("Code du document : ");
        if (m.documentExiste(code)) {
            System.out.println("Un document avec ce code existe deja.");
            return;
        }
        String titre = lireTexte("Titre : ");
        int annee = lireEntierBorne("Annee de publication (1 - 2026) : ", 1, 2026);

        if (choix == 1) {
            String auteur = lireTexte("Auteur : ");
            int pages = lireEntierPositif("Nombre de pages : ");
            m.ajouterDocument(new Livre(code, titre, annee, auteur, pages));
        } else {
            int numero = lireEntierPositif("Numero de la revue : ");
            String periodicite = lireTexte("Periodicite : ");
            m.ajouterDocument(new Revue(code, titre, annee, numero, periodicite));
        }
        System.out.println("Document ajoute avec succes.");
    }

    private static void ajouterAdherent(int choix) {
        int id = lireEntierPositif("ID de l'adherent : ");
        if (m.rechercherAdherent(id) != null) {
            System.out.println("Un adherent avec cet ID existe deja.");
            return;
        }
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prenom : ");
        String email = lireEmail("Email : ");

        if (choix == 3) {
            m.ajouterAdherent(new Etudiant(id, nom, prenom, email));
        } else {
            m.ajouterAdherent(new Enseignant(id, nom, prenom, email));
        }
        System.out.println("Adherent ajoute avec succes.");
    }

    /*
     * Partie VIII (Classe interne anonyme) :
     * - Role : creer et instancier en une seule expression une classe sans nom qui implemente
     *   l'interface ActionDocument pour un usage ponctuel.
     * - Difference avec une classe interne ordinaire : une classe interne ordinaire possede un nom,
     *   peut definir des constructeurs et etre instanciee plusieurs fois, alors qu'une classe interne
     *   anonyme n'a pas de nom, n'a pas de constructeur explicite et sert a une implementation unique.
     */
    private static void afficherTousLesDocuments() {
        ActionDocument actionAffichage = new ActionDocument() {
            @Override
            public void executer() {
                System.out.println("--- Consultation des documents de la mediatheque ---");
            }
        };
        actionAffichage.executer();
        m.afficherDocuments();
    }

    /*
     * Partie IV (Gestion des references null) :
     * Difference entre une reference null et un objet correctement instancie :
     * - Une reference null ne pointe vers aucun objet en memoire ; acceder a ses methodes ou
     *   attributs provoque une NullPointerException.
     * - Un objet instancie avec new possede une adresse memoire valide et des attributs initialises.
     */
    private static void rechercherDocumentMenu() {
        if (m.estVideDocuments()) {
            System.out.println("Aucun document enregistre.");
            return;
        }
        System.out.println("Critere de recherche : 1. Par code  2. Par titre  3. Par titre et annee");
        int critere = lireEntierBorne("Votre choix : ", 1, 3);

        Document d;
        if (critere == 1) {
            d = m.rechercherDocument(lireEntierPositif("Code : "));
        } else if (critere == 2) {
            d = m.rechercherDocument(lireTexte("Titre : "));
        } else {
            String titre = lireTexte("Titre : ");
            int annee = lireEntierBorne("Annee de publication (1 - 2026) : ", 1, 2026);
            d = m.rechercherDocument(titre, annee);
        }

        // Partie IV Q2-Q3 : Verification avant utilisation pour eviter NullPointerException.
        if (d != null) {
            d.afficherDetails();
        } else {
            System.out.println("Document introuvable.");
        }
    }

    private static void emprunterDocument() {
        if (m.estVideAdherents() || m.estVideDocuments()) {
            System.out.println("Il faut au moins un adherent et un document enregistres.");
            return;
        }
        int id = lireEntierPositif("ID de l'adherent : ");
        Adherent adherent = m.rechercherAdherent(id);
        if (adherent == null) {
            System.out.println("Adherent introuvable.");
            return;
        }
        int code = lireEntierPositif("Code du document : ");
        if (!m.documentExiste(code)) {
            System.out.println("Document introuvable.");
            return;
        }
        Document d = m.rechercherDocument(code);
        if (m.verifierDisponibilite(code)
                && RegleEmprunt.verifierConditionsEmprunt(adherent, d)
                && m.peutEtreEmprunte(d)) {
            // Partie VII Q4 : Manipulation de l'objet via une reference de type interface Empruntable.
            Empruntable empruntable = d;
            empruntable.emprunter();
            System.out.println("Document emprunte avec succes par " + adherent.getNom() + " " + adherent.getPrenom() + ".");
            RegleEmprunt.afficherRegles();
        } else {
            System.out.println("Emprunt impossible : ce document est deja emprunte.");
        }
    }

    private static void retournerDocument() {
        if (m.estVideAdherents() || m.estVideDocuments()) {
            System.out.println("Il faut au moins un adherent et un document enregistres.");
            return;
        }
        int id = lireEntierPositif("ID de l'adherent : ");
        if (m.rechercherAdherent(id) == null) {
            System.out.println("Adherent introuvable.");
            return;
        }
        Document d = m.rechercherDocument(lireEntierPositif("Code du document : "));
        if (d == null) {
            System.out.println("Document introuvable.");
        } else if (!d.estDisponible()) {
            Empruntable empruntable = d;
            empruntable.retourner();
            System.out.println("Document retourne avec succes.");
        } else {
            System.out.println("Ce document n'est pas actuellement emprunte.");
        }
    }

    private static void afficherStatistiquesEtAdherents() {
        // Partie VIII : Creation et utilisation de Statistiques sans instancier Mediatheque.
        Mediatheque.Statistiques stats = new Mediatheque.Statistiques();
        stats.afficherNombreTotalDocuments();
        stats.afficherNombreLivres();
        stats.afficherNombreRevues();
        stats.afficherNombreAdherents();
        Document.afficherNombreDocuments();
        System.out.println("--- Liste des adherents ---");
        m.afficherAdherents();
    }

    private static void afficherHistoriqueDocument() {
        if (m.estVideDocuments()) {
            System.out.println("Aucun document enregistre.");
            return;
        }
        Document d = m.rechercherDocument(lireEntierPositif("Code du document : "));
        if (d == null) {
            System.out.println("Document introuvable.");
            return;
        }
        // Partie VIII Q4 : Creation d'un objet Historique a partir d'un objet Document.
        Document.Historique historique = d.new Historique();
        historique.afficherHistorique();
    }

    private static void supprimerDocumentMenu() {
        if (m.estVideDocuments()) {
            System.out.println("Aucun document enregistre.");
            return;
        }
        int code = lireEntierPositif("Code du document a supprimer : ");
        if (m.supprimerDocument(code)) {
            System.out.println("Document supprime et reference liberee.");
        } else {
            System.out.println("Document introuvable.");
        }
    }
}
