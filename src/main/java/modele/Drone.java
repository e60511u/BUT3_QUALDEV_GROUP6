package modele;

import enumerations.EDirection;
import interfaces.IRobotStrategie;
import strategie.StrategieDeplacement;
import modele.Position3D;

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
        this.altitude = zInit;
        this.altitudeMax = altitudeMax;
        this.altitudeMin = altitudeMin;
        this.sens = sens;
        this.strategieDeplacement = strategieDeplacement;
        this.grille = new Grille3D(lignes, colonnes, hauteur);
        this.positionDepart = new Position3D(posX, posY, zInit);
        this.caseFinale = new Case(posX, posY);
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

    public void decoller() { if (altitude < altitudeMax) altitude = altitudeMax; }

    public void atterrir() { if (altitude > altitudeMin) altitude = altitudeMin; }

    public void revenirAuPointDepart() {
        caseFinale = new Case(positionDepart.getX(), positionDepart.getY());
        altitude = positionDepart.getZ();
    }

    public boolean estDansLesLimites(int x, int y, int z) {
        if (grille instanceof Grille3D) {
            return ((Grille3D) grille).estDansLaGrille3D(x, y, z);
        }
        return false;
    }
}