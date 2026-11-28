package fr.iutmetz.info;

/**
 * Strategie de deplacement selon le type de robot (pattern Strategy).
 */
public interface StrategieDeplacement {
    void deplacer(IRobot robot, EDeplacement instruction) throws DeplacementException;
}