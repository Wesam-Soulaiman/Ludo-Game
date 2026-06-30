
class Stone {
    private final int stoneNumber;
    private int iIndex;
    private int jIndex;
    private final String color;
    private boolean takenOut;
    private boolean completed;

    Stone(int stoneNumber, String color) {
        this.stoneNumber = stoneNumber + 1;
        this.color = color;
    }

    String getColor() {
        return color;
    }

    int getStoneNumber() {
        return stoneNumber;
    }

    int getI() {
        return iIndex;
    }

    int getJ() {
        return jIndex;
    }

    void setI(int i) {
        iIndex = i;
    }

    void setJ(int j) {
        jIndex = j;
    }

    void setTakenOut(boolean mode) {
        takenOut = mode;
    }

    boolean isTakenOut() {
        return takenOut;
    }

    void setCompleted(boolean mode) {
        completed = mode;
    }

    boolean isCompleted() {
        return completed;
    }

}
