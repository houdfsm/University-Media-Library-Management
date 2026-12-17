package mediatheque.service;

import mediatheque.model.Adherent;
import mediatheque.model.Document;

/**
 * Partie II (Q1, Q3, Q4) & Partie VIII : Classe finale definissant les regles d'emprunt.
 *
 * Avantages d'une classe final dans ce contexte (Partie VIII) :
 * - Empeche toute classe derivee de modifier ou contourner les regles metier
 *   (duree maximale, verification d'eligibilite).
 * - Garantit la securite, la fiabilite et la coherence des conditions d'emprunt
 *   dans toute l'application.
 */
public final class RegleEmprunt {
    // Partie II Q1 : Constante representant la duree maximale d'un emprunt (en jours).
    public static final int DUREE_MAX_EMPRUNT = 7;

    private RegleEmprunt() {
    }

    // Partie VIII Q2 : Methode verifiant les conditions necessaires pour autoriser un emprunt.
    public static boolean verifierConditionsEmprunt(Adherent adherent, Document document) {
        if (adherent == null || document == null) {
            return false;
        }
        return document.estDisponible();
    }

    public static void afficherRegles() {
        System.out.println("Regle d'emprunt : duree maximale autorisee = " + DUREE_MAX_EMPRUNT + " jours.");
    }

    // Partie II Q4 & Partie VIII Q3 : Tentative de creation d'une classe derivee de RegleEmprunt :
    // class RegleSpeciale extends RegleEmprunt { }
    // Observation : Erreur de compilation ("cannot inherit from final mediatheque.service.RegleEmprunt").
    // Une classe declaree final ne peut jamais avoir de classe fille.
}
