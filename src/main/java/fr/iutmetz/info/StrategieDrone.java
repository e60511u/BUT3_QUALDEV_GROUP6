package fr.iutmetz.info;

/**
 * Strategie de deplacement pour un drone (mouvements horizontaux).
 */
public class StrategieDrone implements StrategieDeplacement {

    @Override
    public void deplacer(IRobot robot, EDeplacement instruction) throws DeplacementException {
        if (robot == null || instruction == null) {
            throw new DeplacementException("Arguments invalides");
        }
        // Le drone reutilise les rotations; l'avance est horizontale selon l'orientation.
        switch (instruction) {
            case A:
                avancer(robot);
                break;
            case G:
                robot.setOrientation(robot.getOrientation().gauche());
                break;
            case D:
                robot.setOrientation(robot.getOrientation().droite());
                break;
        }
    }

    private void avancer(IRobot robot) throws DeplacementException {
        Position p = robot.getPosition();
        Position next = new Position(p.getX(), p.getY(), p.getZ());
        switch (robot.getOrientation()) {
            case N: next.setY(next.getY() - 1); break;
            case S: next.setY(next.getY() + 1); break;
            case E: next.setX(next.getX() + 1); break;
            case W: next.setX(next.getX() - 1); break;
        }
        if (!robot.getGrille().contient(next)) {
            throw new DeplacementException("Deplacement hors grille: " + next);
        }
        robot.setPosition(next);
    }
}