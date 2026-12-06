package modele;

import enumerations.EDirection;
import exceptions.DeplacementException;
import interfaces.IRobotStrategie;
import strategie.StrategieDeplacement;

public class Drone implements IRobotStrategie {

    private Case caseFinale;
    private EDirection sens;
    private Grille grille;
    private StrategieDeplacement strategieDeplacement;
    private int altitude;
    private final int altitudeMax;
    private final int altitudeMin;
    private Position3D positionDepart;

    public Drone(int lignes, int colonnes, int hauteur, int posX, int posY, int zInit,
                 EDirection sens, StrategieDeplacement strategieDeplacement,
                 int altitudeMax, int altitudeMin) {
        if (altitudeMin < 0 || altitudeMax < altitudeMin) {
            throw new IllegalArgumentException("Les altitudes sont invalides");
        }
        if (altitudeMax > hauteur) {
            throw new IllegalArgumentException("L'altitude maximale depasse la grille");
        }
        if (zInit < altitudeMin || zInit > altitudeMax) {
            throw new IllegalArgumentException("L'altitude initiale est invalide");
        }
        this.altitude = zInit;
        this.altitudeMax = altitudeMax;
        this.altitudeMin = altitudeMin;
        this.sens = sens;
        this.strategieDeplacement = strategieDeplacement;
        this.grille = new Grille3D(lignes, colonnes, hauteur);
        this.positionDepart = new Position3D(posX, posY, zInit);
        this.caseFinale = this.grille.getCase(posX, posY);
    }

    @Override
    public Case getCaseFinale() { return caseFinale; }

    @Override
    public void setCaseFinale(Case caseFinale) { this.caseFinale = caseFinale; }

    @Override
    public EDirection getSens() { return sens; }

    @Override
    public void setSens(EDirection sens) { this.sens = sens; }

    @Override
    public Grille getGrille() { return grille; }

    @Override
    public StrategieDeplacement getStrategieDeplacement() { return strategieDeplacement; }

    @Override
    public void setStrategieDeplacement(StrategieDeplacement strategieDeplacement) {
        this.strategieDeplacement = strategieDeplacement;
    }

    public int getAltitude() { return altitude; }

    public void setAltitude(int altitude) {
        if (altitude >= altitudeMin && altitude <= altitudeMax) {
            this.altitude = altitude;
        }
    }

    public Position3D getPositionDepart() { return positionDepart; }

    public void decoller() {
        if (altitude <= altitudeMin) {
            altitude = altitudeMax;
        }
    }

    public void deplacerHorizontal(int deltaX, int deltaY) throws DeplacementException {
        int x = caseFinale.getX() + deltaX;
        int y = caseFinale.getY() + deltaY;
        if (!estDansLesLimites(x, y, altitude)) {
            throw new DeplacementException("Deplacement Impossible !");
        }
        caseFinale = new Case(x, y);
    }

    public void deplacerVertical(int deltaZ) throws DeplacementException {
        int z = altitude + deltaZ;
        if (z < altitudeMin || z > altitudeMax
                || !estDansLesLimites(caseFinale.getX(), caseFinale.getY(), z)) {
            throw new DeplacementException("Deplacement Impossible !");
        }
        altitude = z;
    }

    public void monter(int pas) throws DeplacementException {
        if (pas <= 0) {
            throw new IllegalArgumentException("Le pas doit etre positif");
        }
        deplacerVertical(pas);
    }

    public void descendre(int pas) throws DeplacementException {
        if (pas <= 0) {
            throw new IllegalArgumentException("Le pas doit etre positif");
        }
        deplacerVertical(-pas);
    }

    public void deplacerDiagonal(int deltaX, int deltaY, int deltaZ) throws DeplacementException {
        int x = caseFinale.getX() + deltaX;
        int y = caseFinale.getY() + deltaY;
        int z = altitude + deltaZ;
        if (z < altitudeMin || z > altitudeMax || !estDansLesLimites(x, y, z)) {
            throw new DeplacementException("Deplacement Impossible !");
        }
        caseFinale = new Case(x, y);
        altitude = z;
    }

    public void deplacerHorizontal(int deltaX, int deltaY) throws DeplacementException {
        int x = caseFinale.getX() + deltaX;
        int y = caseFinale.getY() + deltaY;
        if (!estDansLesLimites(x, y, altitude)) {
            throw new DeplacementException("Deplacement Impossible !");
        }
        caseFinale = new Case(x, y);
    }

    public void deplacerVertical(int deltaZ) throws DeplacementException {
        int z = altitude + deltaZ;
        if (z < altitudeMin || z > altitudeMax
                || !estDansLesLimites(caseFinale.getX(), caseFinale.getY(), z)) {
            throw new DeplacementException("Deplacement Impossible !");
        }
        altitude = z;
    }

    public void monter(int pas) throws DeplacementException {
        if (pas <= 0) {
            throw new IllegalArgumentException("Le pas doit etre positif");
        }
        deplacerVertical(pas);
    }

    public void descendre(int pas) throws DeplacementException {
        if (pas <= 0) {
            throw new IllegalArgumentException("Le pas doit etre positif");
        }
        deplacerVertical(-pas);
    }

    public void deplacerDiagonal(int deltaX, int deltaY, int deltaZ) throws DeplacementException {
        int x = caseFinale.getX() + deltaX;
        int y = caseFinale.getY() + deltaY;
        int z = altitude + deltaZ;
        if (z < altitudeMin || z > altitudeMax || !estDansLesLimites(x, y, z)) {
            throw new DeplacementException("Deplacement Impossible !");
        }
        caseFinale = new Case(x, y);
        altitude = z;
    }

    public Position3D getPosition() {
        return new Position3D(caseFinale.getX(), caseFinale.getY(), altitude);
    }

    public Position3D volStationnaire() {
        return getPosition();
    }

    public void atterrir() {
        altitude = altitudeMin;
    }

    public void revenirAuPointDepart() throws DeplacementException {
        int deltaX = positionDepart.getX() - caseFinale.getX();
        int deltaY = positionDepart.getY() - caseFinale.getY();
        int deltaZ = positionDepart.getZ() - altitude;
        deplacerDiagonal(deltaX, deltaY, deltaZ);
    }

    public boolean estDansLesLimites(int x, int y, int z) {
        if (grille instanceof Grille3D) {
            return ((Grille3D) grille).estDansLaGrille3D(x, y, z);
        }
        return false;
    }
}