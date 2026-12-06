package strategie;

import static enumerations.EDeplacement.A;
import static enumerations.EDeplacement.G;
import static enumerations.EDirection.EAST;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import enumerations.EDirection;
import exceptions.DeplacementException;
import interfaces.IRobot;
import modele.Case;
import modele.Grille;
import modele.Tondeuse;

public class TestDeplacementStandard {

    @Test(expected = IllegalArgumentException.class)
    public void robotNulRefuse() throws DeplacementException {
        new DeplacementStandard().deplacer(null, A);
    }

    @Test(expected = IllegalArgumentException.class)
    public void commandeNulleRefusee() throws DeplacementException {
        new DeplacementStandard().deplacer(robotSansOrientation(), null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void avancerSansOrientationRefuse() throws DeplacementException {
        new DeplacementStandard().deplacer(robotSansOrientation(), A);
    }

    @Test(expected = IllegalArgumentException.class)
    public void tournerSansOrientationRefuse() throws DeplacementException {
        new DeplacementStandard().deplacer(robotSansOrientation(), G);
    }

    @Test
    public void strategieRapideAvanceDeDeuxCases() throws DeplacementException {
        Tondeuse tondeuse = new Tondeuse(5, 5, 0, 0, EAST);
        new DeplacementRapide().deplacer(tondeuse, A);

        assertEquals(2, tondeuse.getCaseFinale().getX());
    }

    private static IRobot robotSansOrientation() {
        return new IRobot() {
            private Case position = new Case(0, 0);

            @Override
            public Case getCaseFinale() {
                return position;
            }

            @Override
            public void setCaseFinale(Case caseFinale) {
                position = caseFinale;
            }

            @Override
            public EDirection getSens() {
                return null;
            }

            @Override
            public void setSens(EDirection sens) {
            }

            @Override
            public Grille getGrille() {
                return new Grille(5, 5);
            }
        };
    }
}
