package modele;

import java.util.ArrayList;
import java.util.List;

public class Grille {

    private final int lignes;
    private final int colonnes;
    private final List<Case> cases;

    public Grille(int lignes, int colonnes) {
        if (lignes < 0 || colonnes < 0) {
            throw new IllegalArgumentException("Les dimensions de la grille doivent être positives");
        }
        this.lignes = lignes;
        this.colonnes = colonnes;
        this.cases = new ArrayList<>((lignes + 1) * (colonnes + 1));
        initGrille();
    }

    public int getTaille() {
        return cases.size();
    }

    public boolean estDansLaGrille(int x, int y) {
        return x >= 0 && y >= 0 && x <= lignes && y <= colonnes;
    }

    public Case getCase(int x, int y) {
        if (!estDansLaGrille(x, y)) {
            throw new IndexOutOfBoundsException(
                    "Case hors de la grille : (" + x + ", " + y + ")");
        }
        return cases.get(x * (colonnes + 1) + y);
    }

    private void initGrille() {
        for (int x = 0; x <= lignes; x++) {
            for (int y = 0; y <= colonnes; y++) {
                cases.add(new Case(x, y));
            }
        }
    }
}
