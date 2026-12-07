package modele;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TestPosition3D {

    @Test
    public void coordonnees() {
        Position3D position = new Position3D(1, 2, 3);

        assertEquals(1, position.getX());
        assertEquals(2, position.getY());
        assertEquals(3, position.getZ());
    }

    @Test
    public void egalite() {
        Position3D position = new Position3D(1, 2, 3);

        assertTrue(position.equals(position));
        assertTrue(position.equals(new Position3D(1, 2, 3)));
        assertFalse(position.equals(new Position3D(4, 2, 3)));
        assertFalse(position.equals(new Position3D(1, 4, 3)));
        assertFalse(position.equals(new Position3D(1, 2, 4)));
        assertFalse(position.equals(null));
        assertFalse(position.equals("position"));
    }

    @Test
    public void hashCodeCoherentAvecEquals() {
        assertEquals(new Position3D(1, 2, 3).hashCode(),
                new Position3D(1, 2, 3).hashCode());
    }

    @Test
    public void representationTextuelle() {
        assertEquals("(1, 2, 3)", new Position3D(1, 2, 3).toString());
    }
}
