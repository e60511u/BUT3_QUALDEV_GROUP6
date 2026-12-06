package modele;

import static enumerations.EDeplacement.A;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import enumerations.EModeDeplacement;
import exceptions.DeplacementException;
import service.RobotManager;
import strategie.DeplacementRapide;
import strategie.DeplacementStandard;

public class TestAspirateur {

    @Test
    public void aspirateurPiloteParLeMemeGestionnaire() throws DeplacementException {
        Aspirateur aspirateur = new Aspirateur(5, 5, 0, 0, EAST);
        RobotManager manager = new RobotManager(aspirateur);

        manager.deplacement(A);

        assertEquals(1, aspirateur.getCaseFinale().getX());
        assertEquals(0, aspirateur.getCaseFinale().getY());
        assertEquals(EAST, aspirateur.getSens());
    }

    @Test
    public void aspirateurUtiliseLaStrategieRapide() throws DeplacementException {
        Aspirateur aspirateur = new Aspirateur(5, 5, 0, 2, EAST, EModeDeplacement.RAPIDE);
        new RobotManager(aspirateur).deplacement(A);

        assertEquals(2, aspirateur.getCaseFinale().getX());
        assertEquals(2, aspirateur.getCaseFinale().getY());
        assertTrue(aspirateur.getStrategieDeplacement() instanceof DeplacementRapide);
    }

    @Test
    public void strategieInjectableSansMode() throws DeplacementException {
        Aspirateur aspirateur = new Aspirateur(5, 5, 1, 3, NORTH);
        aspirateur.setStrategieDeplacement(new DeplacementRapide());
        new RobotManager(aspirateur).deplacement(A);

        assertEquals(1, aspirateur.getCaseFinale().getX());
        assertEquals(1, aspirateur.getCaseFinale().getY());
        assertTrue(aspirateur.getStrategieDeplacement() instanceof DeplacementRapide);
    }

    @Test(expected = IllegalArgumentException.class)
    public void modeNullRefuse() {
        new Aspirateur(5, 5, 1, 1, NORTH, null);
    }

    @Test
    public void strategieStandardParDefaut() {
        Aspirateur aspirateur = new Aspirateur(5, 5, 1, 1, NORTH);
        assertTrue(aspirateur.getStrategieDeplacement() instanceof DeplacementStandard);
    }

    @Test
    public void descriptionTextuelle() {
        Aspirateur aspirateur = new Aspirateur(5, 5, 2, 3, EAST);

        assertTrue(aspirateur.toString().contains("X = 2"));
        assertTrue(aspirateur.toString().contains("Y = 3"));
    }
}
