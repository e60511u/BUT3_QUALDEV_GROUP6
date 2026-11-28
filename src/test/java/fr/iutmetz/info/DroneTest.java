package fr.iutmetz.info;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DroneTest {

    @Test
    void testDecollerAtterrir() throws DeplacementException {
        Grille g = new Grille(5, 5, 5);
        Drone d = new Drone(new Position(2, 2, 0), EDirection.N, g);
        d.decoller();
        assertTrue(d.isEnVol());
        assertEquals(1, d.getPosition().getZ());
        d.atterrir();
        assertFalse(d.isEnVol());
        assertEquals(0, d.getPosition().getZ());
    }

    @Test
    void testMonteeDescente() throws DeplacementException {
        Grille g = new Grille(5, 5, 5);
        Drone d = new Drone(new Position(2, 2, 0), EDirection.N, g);
        d.decoller();
        d.monter();
        assertEquals(2, d.getPosition().getZ());
        d.descendre();
        assertEquals(1, d.getPosition().getZ());
    }

    @Test
    void testPiloterVers() throws DeplacementException {
        Grille g = new Grille(5, 5, 5);
        Drone d = new Drone(new Position(0, 0, 0), EDirection.N, g);
        d.piloterVers(3, 4, 2);
        assertEquals(new Position(3, 4, 2), d.getPosition());
        assertTrue(d.isEnVol());
    }

    @Test
    void testCibleHorsLimites() {
        Grille g = new Grille(5, 5, 5);
        Drone d = new Drone(new Position(0, 0, 0), EDirection.N, g);
        assertThrows(DeplacementException.class, () -> d.piloterVers(10, 10, 10));
    }

    @Test
    void testRetourDepart() throws DeplacementException {
        Grille g = new Grille(5, 5, 5);
        Drone d = new Drone(new Position(1, 1, 0), EDirection.N, g);
        d.decoller();
        d.piloterVers(3, 3, 2);
        d.retourAuDepart();
        assertEquals(new Position(1, 1, 0), d.getPosition());
        assertFalse(d.isEnVol());
    }
}