import java.util.HashMap;
import java.util.Map;

class GameState {
    Map<String, Stone[]> stonePositions;
    String currentPlayer;
    int lastDiceRoll;

    GameState(Map<String, Stone[]> stonePositions, String currentPlayer, int lastDiceRoll) {
        this.stonePositions = new HashMap<>(stonePositions);
        this.currentPlayer = currentPlayer;
        this.lastDiceRoll = lastDiceRoll;
    }

    GameState cloneState() {
        Map<String, Stone[]> newPositions = new HashMap<>();
        for (Map.Entry<String, Stone[]> entry : stonePositions.entrySet()) {
            Stone[] newStones = new Stone[entry.getValue().length];
            for (int i = 0; i < entry.getValue().length; i++) {
                newStones[i] = new Stone(entry.getValue()[i].getStoneNumber() - 1, entry.getKey());
                newStones[i].setI(entry.getValue()[i].getI());
                newStones[i].setJ(entry.getValue()[i].getJ());
                newStones[i].setTakenOut(entry.getValue()[i].isTakenOut());
                newStones[i].setCompleted(entry.getValue()[i].isCompleted());
            }
            newPositions.put(entry.getKey(), newStones);
        }
        return new GameState(newPositions, currentPlayer, lastDiceRoll);
    }
}