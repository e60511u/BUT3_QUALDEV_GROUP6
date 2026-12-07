package strategie;

import static enumerations.EDeplacement.A;
import static enumerations.EDeplacement.D;
import static enumerations.EDeplacement.G;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static enumerations.EDirection.WEST;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import enumerations.EDirection;
import exceptions.DeplacementException;
import modele.Drone;
import service.RobotManager;

public class TestDroneDeplacementStandard {

    private static Drone drone(EDirection sens) {
        return new Drone(5, 5, 10, 2, 2, 2, sens,
                new DroneDeplacementStandard(), 6, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void robotNulRefuse() throws DeplacementException {
        new DroneDeplacementStandard().deplacer(null, A);
    }

    @Test(expected = IllegalArgumentException.class)
    public void commandeNulleRefusee() throws DeplacementException {
        new DroneDeplacementStandard().deplacer(drone(NORTH), null);
    }

    @Test
    public void avancerVersLeNord() throws DeplacementException {
        Drone drone = drone(NORTH);

        new DroneDeplacementStandard().deplacer(drone, A);

        assertEquals(2, drone.getCaseFinale().getX());
        assertEquals(1, drone.getCaseFinale().getY());
        assertEquals(2, drone.getAltitude());
    }

    @Test
    public void avancerVersLEst() throws DeplacementException {
        Drone drone = drone(EAST);

        new DroneDeplacementStandard().deplacer(drone, A);

        assertEquals(3, drone.getCaseFinale().getX());
        assertEquals(2, drone.getCaseFinale().getY());
    }

    @Test
    public void avancerVersLeSud() throws DeplacementException {
        Drone drone = drone(SOUTH);

        new DroneDeplacementStandard().deplacer(drone, A);

        assertEquals(2, drone.getCaseFinale().getX());
        assertEquals(3, drone.getCaseFinale().getY());
    }

    @Test
    public void avancerVersLOuest() throws DeplacementException {
        Drone drone = drone(WEST);

        new DroneDeplacementStandard().deplacer(drone, A);

        assertEquals(1, drone.getCaseFinale().getX());
        assertEquals(2, drone.getCaseFinale().getY());
    }

    @Test
    public void tournerAGauche() throws DeplacementException {
        Drone drone = drone(NORTH);

        new DroneDeplacementStandard().deplacer(drone, G);

        assertEquals(WEST, drone.getSens());
    }

    @Test
    public void tournerADroite() throws DeplacementException {
        Drone drone = drone(NORTH);

        new DroneDeplacementStandard().deplacer(drone, D);

        assertEquals(EAST, drone.getSens());
    }

    @Test(expected = IllegalArgumentException.class)
    public void avancerSansOrientationRefuse() throws DeplacementException {
        new DroneDeplacementStandard().deplacer(drone(null), A);
    }

    @Test(expected = IllegalArgumentException.class)
    public void tournerAGaucheSansOrientationRefuse() throws DeplacementException {
        new DroneDeplacementStandard().deplacer(drone(null), G);
    }

    @Test(expected = IllegalArgumentException.class)
    public void tournerADroiteSansOrientationRefuse() throws DeplacementException {
        new DroneDeplacementStandard().deplacer(drone(null), D);
    }

    @Test
    public void avancerHorsDeLaGrilleRefuse() {
        Drone drone = new Drone(5, 5, 10, 0, 0, 2, WEST,
                new DroneDeplacementStandard(), 6, 0);

        try {
            new DroneDeplacementStandard().deplacer(drone, A);
            org.junit.Assert.fail("Le deplacement hors grille doit etre refuse");
        } catch (DeplacementException attendue) {
            assertEquals(0, drone.getCaseFinale().getX());
            assertEquals(0, drone.getCaseFinale().getY());
        }
    }

    @Test
    public void pilotageViaLeGestionnaire() throws DeplacementException {
        Drone drone = drone(NORTH);
        RobotManager manager = new RobotManager(drone);

        manager.deplacement(A);
        manager.deplacement(D);
        manager.deplacement(A);

        assertEquals(3, drone.getCaseFinale().getX());
        assertEquals(1, drone.getCaseFinale().getY());
        assertEquals(EAST, drone.getSens());
    }
}
