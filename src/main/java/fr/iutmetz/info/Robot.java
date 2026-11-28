package fr.iutmetz.info;

/**
 * Robot au sol de type tondeuse.
 */
public class Robot implements IRobot {
    private Position position;
    private EDirection orientation;
    private final Grille grille;
    private final StrategieDeplacement strategie;

    public Robot(Position position, EDirection orientation, Grille grille) {
        this(position, orientation, grille, new StrategieTondeuse());
    }

    public Robot(Position position, EDirection orientation, Grille grille, StrategieDeplacement strategie) {
        if (position == null || orientation == null || grille == null || strategie == null) {
            throw new IllegalArgumentException("Arguments null");
        }
        if (!grille.contient(position)) {
            throw new IllegalArgumentException("Position hors grille");
        }
        this.position = position;
        this.orientation = orientation;
        this.grille = grille;
        this.strategie = strategie;
    }

    @Override
    public Position getPosition() { return position; }

    @Override
    public void setPosition(Position position) { this.position = position; }

    @Override
    public EDirection getOrientation() { return orientation; }

    @Override
    public void setOrientation(EDirection orientation) { this.orientation = orientation; }

    @Override
    public Grille getGrille() { return grille; }

    @Override
    public void executer(EDeplacement instruction) throws DeplacementException {
        strategie.deplacer(this, instruction);
    }

    @Override
    public void avancer() throws DeplacementException {
        strategie.deplacer(this, EDeplacement.A);
    }

    @Override
    public void tournerGauche() {
        try {
            strategie.deplacer(this, EDeplacement.G);
        } catch (DeplacementException e) {
            // ne devrait pas arriver pour une rotation
        }
    }

    @Override
    public void tournerDroite() {
        try {
            strategie.deplacer(this, EDeplacement.D);
        } catch (DeplacementException e) {
            // ne devrait pas arriver pour une rotation
        }
    }

    @Override
    public String toString() {
        return "Robot[pos=" + position + ", dir=" + orientation + "]";
    }
}