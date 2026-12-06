package enumerations;

public enum EModeDeplacement {

    STANDARD,
    RAPIDE;

    public static EModeDeplacement verifier(EModeDeplacement mode) {
        if (mode == null) {
            throw new IllegalArgumentException("Le mode de déplacement ne peut pas être null");
        }
        return mode;
    }
}
