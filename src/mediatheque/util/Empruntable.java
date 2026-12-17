package mediatheque.util;

/**
 * Partie VII : Interface definissant le contrat d'emprunt et de retour.
 */
public interface Empruntable {
    void emprunter();
    void retourner();
    boolean estDisponible();
}
