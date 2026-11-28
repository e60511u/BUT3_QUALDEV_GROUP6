package fr.iutmetz.info;

/**
 * Gestion des deplacements a partir d'une sequence d'instructions.
 */
public class RobotManager {

    public void executerSequence(IRobot robot, String instructions) throws DeplacementException {
        if (robot == null || instructions == null) {
            throw new DeplacementException("Arguments invalides");
        }
        for (char c : instructions.toCharArray()) {
            EDeplacement instr;
            switch (Character.toUpperCase(c)) {
                case 'A': instr = EDeplacement.A; break;
                case 'G': instr = EDeplacement.G; break;
                case 'D': instr = EDeplacement.D; break;
                default: throw new DeplacementException("Instruction inconnue: " + c);
            }
            robot.executer(instr);
        }
    }
}