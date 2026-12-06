package modele;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TestCase {

    @Test
    public void coordonnees() {
        Case uneCase = new Case(4, 2);

        assertEquals(4, uneCase.getX());
        assertEquals(2, uneCase.getY());
    }

    @Test
    public void egalite() {
        Case uneCase = new Case(4, 2);

        assertTrue(uneCase.equals(uneCase));
        assertTrue(uneCase.equals(new Case(4, 2)));
        assertFalse(uneCase.equals(new Case(2, 4)));
        assertFalse(uneCase.equals(null));
        assertFalse(uneCase.equals("case"));
    }

    @Test
    public void hashCodeCoherentAvecEquals() {
        assertEquals(new Case(4, 2).hashCode(), new Case(4, 2).hashCode());
    }

    @Test
    public void representationTextuelle() {
        assertEquals("(4, 2)", new Case(4, 2).toString());
    }
}
