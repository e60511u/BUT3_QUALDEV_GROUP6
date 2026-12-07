package modele;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class TestGrille {

    private Grille grille;

    @Before
    public void setUp() {
        this.grille = new Grille(5, 5);
    }

    @Test
    public void testVerifierNombreCases() {
        assertEquals(36, grille.getTaille());
    }

    @Test
    public void limitesHorizontales() {
        assertTrue(grille.estDansLaGrille(0, 0));
        assertTrue(grille.estDansLaGrille(5, 5));
        assertFalse(grille.estDansLaGrille(-1, 0));
        assertFalse(grille.estDansLaGrille(0, -1));
        assertFalse(grille.estDansLaGrille(6, 0));
        assertFalse(grille.estDansLaGrille(0, 6));
    }

    @Test
    public void recuperationDUneCase() {
        Case uneCase = grille.getCase(2, 3);

        assertSame(uneCase, grille.getCase(2, 3));
        assertEquals(2, uneCase.getX());
        assertEquals(3, uneCase.getY());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void caseHorsGrilleEnXRefusee() {
        grille.getCase(6, 0);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void caseHorsGrilleEnYRefusee() {
        grille.getCase(0, 6);
    }

    @Test(expected = IllegalArgumentException.class)
    public void lignesNegativesRefusees() {
        new Grille(-1, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void colonnesNegativesRefusees() {
        new Grille(5, -1);
    }
}
