
class Player {
    private final String color;
    private int numberRolled;
    boolean didKill;
    boolean isStoneComplete;
    private boolean hasRolledSix;
    private int consecutiveTurns = 0;
    final Stone[] stone;
    private final boolean isBot;

    Player(String color, boolean isBot) {
        this.color = color;
        this.isBot = isBot;
        stone = new Stone[4];
        for (int i = 0; i < 4; i++)
            stone[i] = new Stone(i, color);
    }

    boolean isBot() {
        return isBot;
    }

    void rollDice() {
        numberRolled = new Dice().roll();
        hasRolledSix = numberRolled == 6;
        didKill = false;
        isStoneComplete = false;
    }

    Stone getStone(int stoneNumber) {
        return stone[stoneNumber];
    }

    String getColor() {
        return color;
    }

    int getNumberRolled() {
        return numberRolled;
    }

    boolean hasRolledSix() {
        return hasRolledSix;
    }

    boolean isStoneComplete() {
        return isStoneComplete;
    }

    boolean didKill() {
        return didKill;
    }

    void incrementConsecutiveTurns() {
        consecutiveTurns++;
    }

    void resetConsecutiveTurns() {
        consecutiveTurns = 0;
    }

    int getConsecutiveTurns() {
        return consecutiveTurns;
    }


    @Override
    public String toString() {
        return "Player " + color;
    }

    boolean hasWon() {
        for (int i = 0; i < 4; i++)
            if (!stone[i].isCompleted())
                return false;
        return true;
    }
}