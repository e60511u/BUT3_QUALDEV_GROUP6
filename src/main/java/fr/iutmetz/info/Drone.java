package fr.iutmetz.info;

/**
 * Drone evoluant dans un espace 3D (X, Y, Z).
 */
public class Drone implements IRobot {
    private Position position;
    private EDirection orientation;
    private final Grille grille;
    private final Position depart;
    private boolean enVol;
    private final StrategieDeplacement strategie;

    public Drone(Position position, EDirection orientation, Grille grille) {
        this(position, orientation, grille, new StrategieDrone());
    }

    public Drone(Position position, EDirection orientation, Grille grille, StrategieDeplacement strategie) {
        if (position == null || orientation == null || grille == null || strategie == null) {
            throw new IllegalArgumentException("Arguments null");
        }
        if (!grille.contient(position)) {
            throw new IllegalArgumentException("Position hors grille");
        }
        this.position = position;
        this.orientation = orientation;
        this.grille = grille;
        this.depart = new Position(position.getX(), position.getY(), position.getZ());
        this.enVol = (position.getZ() > 0);
        this.strategie = strategie;
    }

    @Override
    public Position getPosition() { return position; }

    @Override
    public void setPosition(Position position) {
        if (!grille.contient(position)) {
            throw new IllegalArgumentException("Position hors grille");
        }
        this.position = position;
    }

    @Override
    public EDirection getOrientation() { return orientation; }

    @Override
    public void setOrientation(EDirection orientation) { this.orientation = orientation; }

    @Override
    public Grille getGrille() { return grille; }

    public boolean isEnVol() { return enVol; }

    public void decoller() throws DeplacementException {
        if (enVol) {
            throw new DeplacementException("Le drone est deja en vol");
        }
        Position next = new Position(position.getX(), position.getY(), 1);
        if (!grille.contient(next)) {
            throw new DeplacementException("Decollage impossible: hors limites");
        }
        position = next;
        enVol = true;
    }

    public void atterrir() throws DeplacementException {
        if (!enVol) {
            throw new DeplacementException("Le drone n'est pas en vol");
        }
        Position next = new Position(position.getX(), position.getY(), 0);
        if (!grille.contient(next)) {
            throw new DeplacementException("Atterrissage impossible: hors limites");
        }
        position = next;
        enVol = false;
    }

    public void monter() throws DeplacementException {
        if (!enVol) throw new DeplacementException("Le drone n'est pas en vol");
        Position next = new Position(position.getX(), position.getY(), position.getZ() + 1);
        if (!grille.contient(next)) {
            throw new DeplacementException("Montee impossible: hors limites");
        }
        position = next;
    }

    public void descendre() throws DeplacementException {
        if (!enVol) throw new DeplacementException("Le drone n'est pas en vol");
        int newZ = position.getZ() - 1;
        if (newZ < 1) {
            throw new DeplacementException("Descente impossible: altitude minimale en vol");
        }
        Position next = new Position(position.getX(), position.getY(), newZ);
        if (!grille.contient(next)) {
            throw new DeplacementException("Descente impossible: hors limites");
        }
        position = next;
    }

    public void volStationnaire() {
        // maintient la position courante
    }

    public void retourAuDepart() {
        position = new Position(depart.getX(), depart.getY(), 0);
        enVol = false;
    }

    public void piloterVers(int x, int y, int z) throws DeplacementException {
        Position cible = new Position(x, y, z);
        if (!grille.contient(cible)) {
            throw new DeplacementException("Cible hors limites: " + cible);
        }
        // Deplacement simple : on rejoint directement la cible (validation des limites faite)
        position = cible;
        enVol = (z > 0);
    }

    @Override
    public void avancer() throws DeplacementException {
        strategie.deplacer(this, EDeplacement.A);
    }

    @Override
    public void tournerGauche() {
        try { strategie.deplacer(this, EDeplacement.G); }
        catch (DeplacementException e) { /* rotation sans risque */ }
    }

    @Override
    public void tournerDroite() {
        try { strategie.deplacer(this, EDeplacement.D); }
        catch (DeplacementException e) { /* rotation sans risque */ }
    }

    @Override
    public void executer(EDeplacement instruction) throws DeplacementException {
        strategie.deplacer(this, instruction);
    }

    @Override
    public String toString() {
        return "Drone[pos=" + position + ", dir=" + orientation + ", vol=" + enVol + "]";
    }
}