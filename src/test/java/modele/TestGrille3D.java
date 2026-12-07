package modele;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TestGrille3D {

    private final Grille3D grille = new Grille3D(5, 5, 4);

    @Test
    public void hauteur() {
        assertEquals(4, grille.getHauteur());
    }

    @Test
    public void tailleHeriteeDeLaGrille() {
        assertEquals(36, grille.getTaille());
    }

    @Test
    public void limitesTridimensionnelles() {
        assertTrue(grille.estDansLaGrille3D(0, 0, 0));
        assertTrue(grille.estDansLaGrille3D(5, 5, 4));
        assertFalse(grille.estDansLaGrille3D(6, 0, 0));
        assertFalse(grille.estDansLaGrille3D(0, 6, 0));
        assertFalse(grille.estDansLaGrille3D(0, 0, -1));
        assertFalse(grille.estDansLaGrille3D(0, 0, 5));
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
    public void hauteurNulleAutorisee() {
        Grille3D plate = new Grille3D(2, 2, 0);

        assertTrue(plate.estDansLaGrille3D(1, 1, 0));
        assertFalse(plate.estDansLaGrille3D(1, 1, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void hauteurNegativeRefusee() {
        new Grille3D(5, 5, -1);
    }
}
