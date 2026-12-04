package service;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobotStrategie;

public class RobotManager {

    private final IRobotStrategie robot;

    public RobotManager(IRobotStrategie robot) {
        if (robot == null) {
            throw new IllegalArgumentException("Un robot est obligatoire");
        }
        this.robot = robot;
    }

    public void deplacement(EDeplacement commande) throws DeplacementException {
        robot.getStrategieDeplacement().deplacer(robot, commande);
    }
}
