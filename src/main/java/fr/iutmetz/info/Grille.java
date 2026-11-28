package fr.iutmetz.info;

/**
 * Gestion de la surface de deplacement.
 * Coordonnees comprises entre (0,0,0) et (maxX,maxY,maxZ) incluses.
 */
public class Grille {
    private final int maxX;
    private final int maxY;
    private final int maxZ;

    public Grille(int maxX, int maxY) {
        this(maxX, maxY, 0);
    }

    public Grille(int maxX, int maxY, int maxZ) {
        if (maxX < 0 || maxY < 0 || maxZ < 0) {
            throw new IllegalArgumentException("Les dimensions doivent etre positives");
        }
        this.maxX = maxX;
        this.maxY = maxY;
        this.maxZ = maxZ;
    }

    public int getMaxX() { return maxX; }
    public int getMaxY() { return maxY; }
    public int getMaxZ() { return maxZ; }

    public boolean contient(Position p) {
        return p.getX() >= 0 && p.getX() <= maxX
            && p.getY() >= 0 && p.getY() <= maxY
            && p.getZ() >= 0 && p.getZ() <= maxZ;
    }
}