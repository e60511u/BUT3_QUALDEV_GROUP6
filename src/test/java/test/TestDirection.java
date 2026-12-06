package test;

import static enumerations.EDirection.*;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import enumerations.EDirection;

public class TestDirection {

    @Test
    public void rotationDroite() {
        assertEquals(EAST, NORTH.tourner(1));
        assertEquals(SOUTH, EAST.tourner(1));
        assertEquals(WEST, SOUTH.tourner(1));
        assertEquals(NORTH, WEST.tourner(1));
    }

    @Test
    public void rotationGauche() {
        assertEquals(WEST, NORTH.tourner(-1));
        assertEquals(NORTH, EAST.tourner(-1));
        assertEquals(EAST, SOUTH.tourner(-1));
        assertEquals(SOUTH, WEST.tourner(-1));
    }

    @Test
    public void rotationComplete() {
        for (EDirection direction : EDirection.values()) {
            assertEquals(direction, direction.tourner(4));
            assertEquals(direction, direction.tourner(-4));
            assertEquals(direction, direction.tourner(0));
        }
    }
}
