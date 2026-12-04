package strategie;

import enumerations.EDeplacement;
import enumerations.EDirection;
import exceptions.DeplacementException;
import modele.Case;
import modele.Drone;
import modele.Position3D;
import interfaces.IRobot;

public class DroneDeplacementStandard implements StrategieDeplacement {

    @Override
    public void deplacer(IRobot robot, EDeplacement commande) throws DeplacementException {
        if (robot == null || commande == null) {
            throw new IllegalArgumentException("Le robot et la commande sont obligatoires");
        }
        Drone drone = (Drone) robot;
        ActionDeplacement action = ActionDeplacement.of(commande);
        action.executer(drone);
    }

    private enum ActionDeplacement {
        AVANCER(EDeplacement.A, (drone) -> avancer(drone)),
        TOURNER_GAUCHE(EDeplacement.G, (drone) -> tournerGauche(drone)),
        TOURNER_DROITE(EDeplacement.D, (drone) -> tournerDroite(drone));

        private final EDeplacement commande;
        private final ExecuteurDrone executeur;

        ActionDeplacement(EDeplacement commande, ExecuteurDrone executeur) {
            this.commande = commande;
            this.executeur = executeur;
        }

        static ActionDeplacement of(EDeplacement commande) {
            for (ActionDeplacement action : values()) {
                if (action.commande == commande) return action;
            }
            throw new IllegalArgumentException("Commande inconnue : " + commande);
        }

        void executer(Drone drone) throws DeplacementException {
            executeur.executer(drone);
        }
    }

    @FunctionalInterface
    private interface ExecuteurDrone {
        void executer(Drone drone) throws DeplacementException;
    }

    private static void avancer(Drone drone) throws DeplacementException {
        EDirection sens = drone.getSens();
        if (sens == null) throw new IllegalArgumentException("Orientation absente");
        Case pos = drone.getCaseFinale();
        int x = pos.getX(), y = pos.getY(), z = drone.getAltitude();

        int nx = x, ny = y, nz = z;
        switch (sens) {
            case NORTH: ny = y - 1; break;
            case EAST:  nx = x + 1; break;
            case SOUTH: ny = y + 1; break;
            case WEST:  nx = x - 1; break;
        }

        if (!drone.estDansLesLimites(nx, ny, nz))
            throw new DeplacementException("D�placement Impossible !");

        Case nouvelleCase = new Case(nx, ny);
        drone.setCaseFinale(nouvelleCase);
        drone.setAltitude(nz);
    }

    private static void tournerGauche(Drone drone) {
        EDirection sens = drone.getSens();
        if (sens == null) throw new IllegalArgumentException("Orientation absente");
        drone.setSens(sens.tourner(-1));
    }

    private static void tournerDroite(Drone drone) {
        EDirection sens = drone.getSens();
        if (sens == null) throw new IllegalArgumentException("Orientation absente");
        drone.setSens(sens.tourner(1));
    }
}