package fr.iutmetz.info;

/**
 * Contrat commun a tous les robots.
 */
public interface IRobot {
    Position getPosition();
    void setPosition(Position position);
    EDirection getOrientation();
    void setOrientation(EDirection orientation);
    Grille getGrille();

    void avancer() throws DeplacementException;
    void tournerGauche();
    void tournerDroite();
    void executer(EDeplacement instruction) throws DeplacementException;
}