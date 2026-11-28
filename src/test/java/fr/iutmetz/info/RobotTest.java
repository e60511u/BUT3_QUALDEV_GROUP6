package fr.iutmetz.info;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RobotTest {

    @Test
    void testAvancerNord() throws DeplacementException {
        Grille g = new Grille(5, 5);
        Robot r = new Robot(new Position(2, 2), EDirection.N, g);
        r.avancer();
        assertEquals(new Position(2, 1), r.getPosition());
    }

    @Test
    void testRotation() {
        Grille g = new Grille(5, 5);
        Robot r = new Robot(new Position(2, 2), EDirection.N, g);
        r.tournerDroite();
        assertEquals(EDirection.E, r.getOrientation());
        r.tournerGauche();
        assertEquals(EDirection.N, r.getOrientation());
    }

    @Test
    void testHorsGrille() {
        Grille g = new Grille(5, 5);
        Robot r = new Robot(new Position(0, 0), EDirection.N, g);
        assertThrows(DeplacementException.class, r::avancer);
    }

    @Test
    void testSequence() throws DeplacementException {
        Grille g = new Grille(5, 5);
        Robot r = new Robot(new Position(1, 2), EDirection.E, g);
        RobotManager m = new RobotManager();
        m.executerSequence(r, "AAG");
        assertEquals(new Position(3, 2), r.getPosition());
        assertEquals(EDirection.N, r.getOrientation());
    }
}