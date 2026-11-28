package fr.iutmetz.info;

/**
 * Exception levee lors d'un deplacement invalide ou impossible.
 */
public class DeplacementException extends Exception {
    public DeplacementException(String message) {
        super(message);
    }
}