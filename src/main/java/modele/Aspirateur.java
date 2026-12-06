package modele;

import enumerations.EDirection;
import enumerations.EModeDeplacement;
import strategie.FabriqueStrategieDeplacement;
import strategie.StrategieDeplacement;

public class Aspirateur extends AbstractRobot {

    public Aspirateur(int lignes, int colonnes, int posX, int posY, EDirection sens) {
        this(lignes, colonnes, posX, posY, sens, EModeDeplacement.STANDARD);
    }

    public Aspirateur(int lignes, int colonnes, int posX, int posY,
                      EDirection sens, EModeDeplacement modeDeplacement) {
        super(lignes, colonnes, posX, posY, sens,
                strategieDe(EModeDeplacement.verifier(modeDeplacement)));
    }

    private static StrategieDeplacement strategieDe(EModeDeplacement mode) {
        return FabriqueStrategieDeplacement.of(mode).creer();
    }

    @Override
    public String toString() {
        return "Aspirateur en X = " + getCaseFinale().getX()
                + ", Y = " + getCaseFinale().getY()
                + ", orientation : " + getSens();
    }
}
