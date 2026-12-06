package interfaces;

import strategie.StrategieDeplacement;

public interface IRobotStrategie extends IRobot {

    StrategieDeplacement getStrategieDeplacement();

    void setStrategieDeplacement(StrategieDeplacement strategieDeplacement);
}
