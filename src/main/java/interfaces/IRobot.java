package interfaces;

import enumerations.EDirection;
import modele.Case;
import modele.Grille;

public interface IRobot {

    Case getCaseFinale();

    void setCaseFinale(Case caseFinale);

    EDirection getSens();

    void setSens(EDirection sens);

    Grille getGrille();
}
