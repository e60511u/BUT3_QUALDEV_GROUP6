package strategie;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;

public interface StrategieDeplacement {

    void deplacer(IRobot robot, EDeplacement commande) throws DeplacementException;
}
