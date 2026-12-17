package mediatheque.util;

// Partie VII : Interface pour les objets pouvant etre empruntes et retournes
public interface Empruntable {
    void emprunter();
    void retourner();
    boolean estDisponible();
}
