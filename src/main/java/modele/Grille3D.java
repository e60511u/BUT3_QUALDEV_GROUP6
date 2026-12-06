package modele;

public class Grille3D extends Grille {

    private final int hauteur;

    public Grille3D(int lignes, int colonnes, int hauteur) {
        super(lignes, colonnes);
        if (hauteur < 0) {
            throw new IllegalArgumentException("La hauteur de la grille doit être positive");
        }
        this.hauteur = hauteur;
    }

    public int getHauteur() { return hauteur; }

    @Override
    public boolean estDansLaGrille(int x, int y) {
        return super.estDansLaGrille(x, y);
    }

    public boolean estDansLaGrille3D(int x, int y, int z) {
        return super.estDansLaGrille(x, y) && z >= 0 && z <= hauteur;
    }
}