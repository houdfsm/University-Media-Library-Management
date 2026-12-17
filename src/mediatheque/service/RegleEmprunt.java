package mediatheque.service;

import mediatheque.model.Adherent;
import mediatheque.model.Document;

// Partie II et Partie VIII : Classe finale definissant les regles d'emprunt
// Avantages d'une classe final : elle protege les regles metier en empechant toute sous classe de modifier ou contourner les conditions d'emprunt
public final class RegleEmprunt {
    // Partie II : Constante representant la duree maximale d'un emprunt en jours
    public static final int DUREE_MAX_EMPRUNT = 7;

    private RegleEmprunt() {
    }

    // Partie VIII : Methode verifiant les conditions necessaires pour emprunter un document
    public static boolean verifierConditionsEmprunt(Adherent adherent, Document document) {
        if (adherent == null || document == null) {
            return false;
        }
        return document.estDisponible();
    }

    public static void afficherRegles() {
        System.out.println("Regle d'emprunt : duree maximale autorisee = " + DUREE_MAX_EMPRUNT + " jours.");
    }

    // Partie II et Partie VIII : Tentative d'heritage de RegleEmprunt
    // class RegleSpeciale extends RegleEmprunt { }
    // Observation : Erreur de compilation car une classe final ne peut pas avoir de classe fille
}
