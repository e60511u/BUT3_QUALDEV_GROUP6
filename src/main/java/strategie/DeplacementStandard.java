package strategie;

import static java.util.Arrays.stream;

import enumerations.EDeplacement;
import enumerations.EDirection;
import exceptions.DeplacementException;
import interfaces.IRobot;
import modele.Case;

public class DeplacementStandard implements StrategieDeplacement {

    @Override
    public void deplacer(IRobot robot, EDeplacement commande) throws DeplacementException {
        if (robot == null || commande == null) {
            throw new IllegalArgumentException("Le robot et la commande sont obligatoires");
        }
        ActionDeplacement.of(commande).executer(this, robot);
    }

    protected int nombreCasesParAvance() {
        return 1;
    }

    private void tourner(IRobot robot, int sensRotation) {
        EDirection sens = robot.getSens();
        if (sens == null) {
            throw new IllegalArgumentException("Orientation du robot absente");
        }

        robot.setSens(sens.tourner(sensRotation));
    }

    private void avancer(IRobot robot, int distance) throws DeplacementException {
        EDirection sens = robot.getSens();
        if (sens == null) {
            throw new IllegalArgumentException("Orientation du robot absente");
        }
        Case position = robot.getCaseFinale();
        int x = position.getX() + sens.getDeltaX() * distance;
        int y = position.getY() + sens.getDeltaY() * distance;

        if (!robot.getGrille().estDansLaGrille(x, y)) {

            throw new DeplacementException("Déplacement Impossible !");
        }
        robot.setCaseFinale(robot.getGrille().getCase(x, y));
    }

    @FunctionalInterface
    private interface Executeur {
        void executer(DeplacementStandard strategie, IRobot robot) throws DeplacementException;
    }

    private enum ActionDeplacement {

        AVANCER(EDeplacement.A,
                (strategie, robot) -> strategie.avancer(robot, strategie.nombreCasesParAvance())),
        TOURNER_GAUCHE(EDeplacement.G,
                (strategie, robot) -> strategie.tourner(robot, -1)),
        TOURNER_DROITE(EDeplacement.D,
                (strategie, robot) -> strategie.tourner(robot, 1));

        private final EDeplacement commande;
        private final Executeur executeur;

        ActionDeplacement(EDeplacement commande, Executeur executeur) {
            this.commande = commande;
            this.executeur = executeur;
        }

        static ActionDeplacement of(EDeplacement commande) {
            return stream(values())
                    .filter(action -> action.commande == commande)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Commande inconnue : " + commande));
        }

        void executer(DeplacementStandard strategie, IRobot robot) throws DeplacementException {
            executeur.executer(strategie, robot);
        }
    }
}
