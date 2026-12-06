package modele;

import enumerations.EDirection;
import enumerations.EModeDeplacement;
import strategie.FabriqueStrategieDeplacement;
import strategie.StrategieDeplacement;

public class Tondeuse extends AbstractRobot {

    private final Case caseDepart;
    private EModeDeplacement modeDeplacement;

    public Tondeuse(int lignes, int colonnes, int posX, int posY, EDirection sens) {
        this(lignes, colonnes, posX, posY, sens, EModeDeplacement.STANDARD);
    }

    public Tondeuse(int lignes, int colonnes, int posX, int posY,
                    EDirection sens, EModeDeplacement modeDeplacement) {
        super(lignes, colonnes, posX, posY, sens,
                strategieDe(verifierMode(modeDeplacement)));
        this.caseDepart = getCaseFinale();
        this.modeDeplacement = modeDeplacement;
    }

    public EModeDeplacement getModeDeplacement() {
        return modeDeplacement;
    }

    public void setModeDeplacement(EModeDeplacement modeDeplacement) {
        EModeDeplacement modeValide = verifierMode(modeDeplacement);
        this.modeDeplacement = modeValide;
        setStrategieDeplacement(strategieDe(modeValide));
    }

    public Case getCaseDepart() {
        return caseDepart;
    }

    private static StrategieDeplacement strategieDe(EModeDeplacement mode) {
        return FabriqueStrategieDeplacement.of(mode).creer();
    }

    private static EModeDeplacement verifierMode(EModeDeplacement mode) {
        return EModeDeplacement.verifier(mode);
    }

    @Override
    public String toString() {
        return "Ma position finale est X = " + getCaseFinale().getX()
                + ", Y = " + getCaseFinale().getY()
                + " et je suis orientée : " + getSens();
    }
}
