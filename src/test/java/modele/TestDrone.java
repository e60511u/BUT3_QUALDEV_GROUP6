package modele;

import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import enumerations.EDirection;
import exceptions.DeplacementException;
import strategie.DeplacementStandard;
import strategie.DroneDeplacementStandard;
import strategie.StrategieDeplacement;

public class TestDrone {

    private static final int HAUTEUR = 10;
    private static final int ALTITUDE_MAX = 6;

    private static Drone nouveauDrone() {
        return new Drone(5, 5, HAUTEUR, 2, 2, 0, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, 0);
    }

    private static Drone nouveauDroneEnVol() {
        Drone drone = nouveauDrone();
        drone.decoller();
        return drone;
    }

    @Test
    public void etatInitial() {
        Drone drone = nouveauDrone();

        assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        assertEquals(new Position3D(2, 2, 0), drone.getPositionDepart());
        assertEquals(2, drone.getCaseFinale().getX());
        assertEquals(2, drone.getCaseFinale().getY());
        assertEquals(NORTH, drone.getSens());
        assertEquals(0, drone.getAltitude());
        assertTrue(drone.getGrille() instanceof Grille3D);
        assertTrue(drone.getStrategieDeplacement() instanceof DroneDeplacementStandard);
    }

    @Test(expected = IllegalArgumentException.class)
    public void altitudeMinimaleNegativeRefusee() {
        new Drone(5, 5, HAUTEUR, 2, 2, 0, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void altitudeMaximaleInferieureALaMinimaleRefusee() {
        new Drone(5, 5, HAUTEUR, 2, 2, 2, NORTH,
                new DroneDeplacementStandard(), 2, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void altitudeMaximaleSuperieureALaGrilleRefusee() {
        new Drone(5, 5, 4, 2, 2, 0, NORTH,
                new DroneDeplacementStandard(), 5, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void altitudeInitialeHorsBornesRefusee() {
        new Drone(5, 5, HAUTEUR, 2, 2, 7, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, 0);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void positionInitialeHorsGrilleRefusee() {
        new Drone(5, 5, HAUTEUR, 6, 2, 0, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, 0);
    }

    @Test
    public void decollerDepuisLeSol() {
        Drone drone = nouveauDrone();

        drone.decoller();

        assertEquals(ALTITUDE_MAX, drone.getAltitude());
    }

    @Test
    public void decollerDepuisUneAltitudeIntermediaireNeChangeRien() {
        Drone drone = new Drone(5, 5, HAUTEUR, 2, 2, 3, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, 0);

        drone.decoller();

        assertEquals(3, drone.getAltitude());
    }

    @Test
    public void atterrirRameneAuSol() {
        Drone drone = nouveauDroneEnVol();

        drone.atterrir();

        assertEquals(0, drone.getAltitude());
    }

    @Test
    public void monterEtDescendre() throws DeplacementException {
        Drone drone = new Drone(5, 5, HAUTEUR, 2, 2, 2, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, 0);

        drone.monter(2);
        assertEquals(4, drone.getAltitude());

        drone.descendre(1);
        assertEquals(3, drone.getAltitude());
    }

    @Test
    public void monterAuDelaDeLAltitudeMaximaleRefuse() {
        Drone drone = new Drone(5, 5, HAUTEUR, 2, 2, 5, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, 0);

        try {
            drone.monter(2);
            org.junit.Assert.fail("Le depassement d'altitude doit etre refuse");
        } catch (DeplacementException attendue) {
            assertEquals(5, drone.getAltitude());
        }
    }

    @Test
    public void descendreSousLAltitudeMinimaleRefuse() {
        Drone drone = new Drone(5, 5, HAUTEUR, 2, 2, 1, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, 0);

        try {
            drone.descendre(2);
            org.junit.Assert.fail("La descente sous l'altitude minimale doit etre refusee");
        } catch (DeplacementException attendue) {
            assertEquals(1, drone.getAltitude());
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void monterAvecPasNulRefuse() throws DeplacementException {
        nouveauDrone().monter(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void monterAvecPasNegatifRefuse() throws DeplacementException {
        nouveauDrone().monter(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void descendreAvecPasNulRefuse() throws DeplacementException {
        nouveauDrone().descendre(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void descendreAvecPasNegatifRefuse() throws DeplacementException {
        nouveauDrone().descendre(-2);
    }

    @Test
    public void deplacerHorizontal() throws DeplacementException {
        Drone drone = nouveauDrone();

        drone.deplacerHorizontal(1, -1);

        assertEquals(new Position3D(3, 1, 0), drone.getPosition());
    }

    @Test
    public void deplacerHorizontalHorsLimitesRefuse() {
        Drone drone = nouveauDrone();

        try {
            drone.deplacerHorizontal(-3, 0);
            org.junit.Assert.fail("La sortie de grille doit etre refusee");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        }
    }

    @Test
    public void deplacerVertical() throws DeplacementException {
        Drone drone = nouveauDroneEnVol();

        drone.deplacerVertical(-2);
        assertEquals(4, drone.getAltitude());

        drone.deplacerVertical(2);
        assertEquals(6, drone.getAltitude());
    }

    @Test
    public void deplacerVerticalAuDelaDuMaximumRefuse() {
        Drone drone = nouveauDroneEnVol();

        try {
            drone.deplacerVertical(1);
            org.junit.Assert.fail("Le depassement d'altitude doit etre refuse");
        } catch (DeplacementException attendue) {
            assertEquals(6, drone.getAltitude());
        }
    }

    @Test
    public void deplacerVerticalSousLeMinimumRefuse() {
        Drone drone = nouveauDrone();

        try {
            drone.deplacerVertical(-1);
            org.junit.Assert.fail("La descente sous le sol doit etre refusee");
        } catch (DeplacementException attendue) {
            assertEquals(0, drone.getAltitude());
        }
    }

    @Test
    public void deplacerDiagonal() throws DeplacementException {
        Drone drone = nouveauDrone();

        drone.deplacerDiagonal(2, 1, 3);

        assertEquals(new Position3D(4, 3, 3), drone.getPosition());
    }

    @Test
    public void deplacerDiagonalHorsGrilleRefuse() {
        Drone drone = nouveauDrone();

        try {
            drone.deplacerDiagonal(4, 0, 0);
            org.junit.Assert.fail("La sortie de grille doit etre refusee");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        }
    }

    @Test
    public void deplacerDiagonalAuDelaDeLAltitudeMaximaleRefuse() {
        Drone drone = nouveauDrone();

        try {
            drone.deplacerDiagonal(0, 0, 7);
            org.junit.Assert.fail("Le depassement d'altitude doit etre refuse");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        }
    }

    @Test
    public void deplacerDiagonalSousLeSolRefuse() {
        Drone drone = nouveauDrone();

        try {
            drone.deplacerDiagonal(0, 0, -1);
            org.junit.Assert.fail("La descente sous le sol doit etre refusee");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        }
    }

    @Test
    public void limitesDeLaGrille() {
        Drone drone = nouveauDrone();

        assertTrue(drone.estDansLesLimites(0, 0, 0));
        assertTrue(drone.estDansLesLimites(5, 5, 10));
        assertFalse(drone.estDansLesLimites(6, 0, 0));
        assertFalse(drone.estDansLesLimites(0, 6, 0));
        assertFalse(drone.estDansLesLimites(0, 0, -1));
        assertFalse(drone.estDansLesLimites(0, 0, 11));
    }

    @Test
    public void volStationnaireConserveLaPosition() throws DeplacementException {
        Drone drone = nouveauDroneEnVol();
        drone.deplacerDiagonal(1, 1, -2);

        Position3D position = drone.getPosition();
        Position3D stationnaire = drone.volStationnaire();

        assertEquals(position, stationnaire);
        assertEquals(position, drone.getPosition());
        assertNotSame(position, stationnaire);
    }

    @Test
    public void revenirAuPointDepart() throws DeplacementException {
        Drone drone = nouveauDroneEnVol();
        drone.deplacerDiagonal(2, 2, -3);

        drone.revenirAuPointDepart();

        assertEquals(new Position3D(2, 2, 0), drone.getPosition());
    }

    @Test
    public void revenirAuPointDepartDepuisLaPositionInitiale() throws DeplacementException {
        Drone drone = new Drone(5, 5, HAUTEUR, 1, 1, 2, NORTH,
                new DroneDeplacementStandard(), ALTITUDE_MAX, 0);

        drone.revenirAuPointDepart();

        assertEquals(new Position3D(1, 1, 2), drone.getPosition());
    }

    @Test
    public void deplacerVersCoordonnees() throws DeplacementException {
        Drone drone = nouveauDrone();

        drone.deplacerVers(4, 3, 5);

        assertEquals(new Position3D(4, 3, 5), drone.getPosition());
    }

    @Test(expected = IllegalArgumentException.class)
    public void deplacerVersPositionNulleRefuse() throws DeplacementException {
        nouveauDrone().deplacerVers((Position3D) null);
    }

    @Test
    public void deplacerVersPositionHorsGrilleRefuse() {
        Drone drone = nouveauDrone();

        try {
            drone.deplacerVers(6, 2, 0);
            org.junit.Assert.fail("La sortie de grille doit etre refusee");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        }
    }

    @Test
    public void deplacerVersAltitudeHorsBornesRefuse() {
        Drone drone = nouveauDrone();

        try {
            drone.deplacerVers(3, 3, 7);
            org.junit.Assert.fail("Le depassement d'altitude doit etre refuse");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        }
    }

    @Test
    public void estPositionValide() {
        Drone drone = nouveauDrone();

        assertTrue(drone.estPositionValide(new Position3D(0, 0, 0)));
        assertTrue(drone.estPositionValide(new Position3D(5, 5, 6)));
        assertFalse(drone.estPositionValide(null));
        assertFalse(drone.estPositionValide(new Position3D(6, 0, 0)));
        assertFalse(drone.estPositionValide(new Position3D(0, 0, -1)));
        assertFalse(drone.estPositionValide(new Position3D(0, 0, 7)));
    }

    @Test
    public void setAltitudeIgnoreLesValeursInvalides() {
        Drone drone = nouveauDrone();

        drone.setAltitude(3);
        assertEquals(3, drone.getAltitude());

        drone.setAltitude(9);
        assertEquals(3, drone.getAltitude());

        drone.setAltitude(-1);
        assertEquals(3, drone.getAltitude());
    }

    @Test
    public void accesseursModifiables() {
        Drone drone = nouveauDrone();
        StrategieDeplacement strategie = new DeplacementStandard();

        drone.setCaseFinale(new Case(0, 0));
        drone.setSens(EAST);
        drone.setStrategieDeplacement(strategie);

        assertEquals(0, drone.getCaseFinale().getX());
        assertEquals(0, drone.getCaseFinale().getY());
        assertEquals(EAST, drone.getSens());
        assertSame(strategie, drone.getStrategieDeplacement());
    }
}
