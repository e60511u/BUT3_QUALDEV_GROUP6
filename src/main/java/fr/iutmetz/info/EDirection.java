package fr.iutmetz.info;

/**
 * Orientations possibles d'un robot au sol.
 */
public enum EDirection {
    N, E, S, W;

    /**
     * Rotation de 90 degres vers la gauche.
     */
    public EDirection gauche() {
        switch (this) {
            case N: return W;
            case W: return S;
            case S: return E;
            case E: return N;
            default: throw new IllegalStateException("Direction inconnue");
        }
    }

    /**
     * Rotation de 90 degres vers la droite.
     */
    public EDirection droite() {
        switch (this) {
            case N: return E;
            case E: return S;
            case S: return W;
            case W: return N;
            default: throw new IllegalStateException("Direction inconnue");
        }
    }
}