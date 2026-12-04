package modele;

import java.util.ArrayList;
import java.util.List;

public class Grille3D extends Grille {

    private final int hauteur;

    public Grille3D(int lignes, int colonnes, int hauteur) {
        super(lignes, colonnes);
        this.hauteur = hauteur;
    }

    public int getHauteur() { return hauteur; }

    @Override
    public boolean estDansLaGrille(int x, int y) {
        return super.estDansLaGrille(x, y);
    }

    public boolean estDansLaGrille3D(int x, int y, int z) {
        return x >= 0 && y >= 0 && z >= 0
                && x <= super.getLignes() && y <= super.getColonnes() && z <= hauteur;
    }
}