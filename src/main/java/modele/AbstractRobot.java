package modele;

import java.util.Objects;

import enumerations.EDirection;
import interfaces.IRobotStrategie;
import strategie.StrategieDeplacement;

public abstract class AbstractRobot implements IRobotStrategie {

    private final Grille grille;
    private Case caseFinale;
    private EDirection sens;
    private StrategieDeplacement strategieDeplacement;

    protected AbstractRobot(int lignes, int colonnes, int posX, int posY,
                            EDirection sens, StrategieDeplacement strategieDeplacement) {
        this.grille = new Grille(lignes, colonnes);
        this.caseFinale = grille.getCase(posX, posY);
        this.sens = Objects.requireNonNull(sens, "L'orientation est obligatoire");
        this.strategieDeplacement = Objects.requireNonNull(
                strategieDeplacement, "La stratégie de déplacement est obligatoire");
    }

    @Override
    public Case getCaseFinale() {
        return caseFinale;
    }

    @Override
    public void setCaseFinale(Case caseFinale) {
        this.caseFinale = Objects.requireNonNull(caseFinale, "La position est obligatoire");
    }

    @Override
    public EDirection getSens() {
        return sens;
    }

    @Override
    public void setSens(EDirection sens) {
        this.sens = Objects.requireNonNull(sens, "L'orientation est obligatoire");
    }

    @Override
    public Grille getGrille() {
        return grille;
    }

    @Override
    public StrategieDeplacement getStrategieDeplacement() {
        return strategieDeplacement;
    }

    @Override
    public void setStrategieDeplacement(StrategieDeplacement strategieDeplacement) {
        this.strategieDeplacement = Objects.requireNonNull(
                strategieDeplacement, "La stratégie de déplacement est obligatoire");
    }
}
