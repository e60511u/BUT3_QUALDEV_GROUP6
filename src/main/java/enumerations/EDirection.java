package enumerations;

public enum EDirection {

    NORTH("N", 0, -1),
    EAST("E", 1, 0),
    SOUTH("S", 0, 1),
    WEST("W", -1, 0);

    private final String code;
    private final int deltaX;
    private final int deltaY;

    EDirection(String code, int deltaX, int deltaY) {
        this.code = code;
        this.deltaX = deltaX;
        this.deltaY = deltaY;
    }

    public String getCode() {
        return code;
    }

    public int getDeltaX() {
        return deltaX;
    }

    public int getDeltaY() {
        return deltaY;
    }

    public EDirection tourner(int quartDeTours) {
        EDirection[] directions = values();
        return directions[Math.floorMod(ordinal() + quartDeTours, directions.length)];
    }
}
