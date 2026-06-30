import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

class LudoBot {
    private int nodesExplored;

    GameState chooseBestMove(GameState state, int depth) {
        nodesExplored = 0;
        List<GameState> possibleMoves = getPossibleMoves(state);
        if (possibleMoves.isEmpty()) return null;

        GameState bestMove = null;
        double bestValue = Double.NEGATIVE_INFINITY;

        for (GameState move : possibleMoves) {
            double value = expectiminimax(move.cloneState(), depth - 1, state.currentPlayer, false, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
            if (value > bestValue) {
                bestValue = value;
                bestMove = move;
            }
        }
        System.out.println("Nodes explored: " + nodesExplored);
        return bestMove;
    }

    private double expectiminimax(GameState state, int depth, String currentPlayer, boolean isMaxPlayer, double alpha, double beta) {
        nodesExplored++;

        if (depth == 0 || isGameOver(state)) {
            return evaluate(state);
        }

        boolean samePlayerTurn = currentPlayer.equals(state.currentPlayer);

        if (isMaxPlayer) {
            double maxEval = Double.NEGATIVE_INFINITY;
            for (GameState child : getPossibleMoves(state)) {
                double eval = expectiminimax(child.cloneState(), depth - 1, samePlayerTurn ? currentPlayer : child.currentPlayer, samePlayerTurn, alpha, beta);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if (alpha >= beta) break;
            }
            return maxEval;
        } else {
            double expectedValue = 0;
            for (int roll = 1; roll <= 6; roll++) {
                GameState chanceState = simulateDiceRoll(state.cloneState(), roll);
                double eval = expectiminimax(chanceState, depth - 1, chanceState.currentPlayer, true, alpha, beta);
                expectedValue += (1.0 / 6) * eval;
                if (expectedValue >= beta) break;
                alpha = Math.max(alpha, expectedValue);
            }
            return expectedValue;
        }
    }

    private boolean isGameOver(GameState state) {
        for (Stone[] stones : state.stonePositions.values()) {
            boolean allCompleted = Arrays.stream(stones).allMatch(Stone::isCompleted);
            if (allCompleted) return true;
        }
        return false;
    }

    List<GameState> getPossibleMoves(GameState state) {
        List<GameState> possibleMoves = new ArrayList<>();
        Stone[] stones = state.stonePositions.get(state.currentPlayer);

        for (Stone stone : stones) {
            GameState nextState = state.cloneState();
            LudoBoard clonedBoard = new LudoBoard();
            initializeBoardState(clonedBoard, nextState);
            Stone simulatedStone = nextState.stonePositions.get(state.currentPlayer)[stone.getStoneNumber() - 1];

            if (!simulatedStone.isTakenOut() && state.lastDiceRoll == 6) {
                if (clonedBoard.takenStoneOut(simulatedStone)) {
                    possibleMoves.add(nextState);
                }
            } else if (simulatedStone.isTakenOut()) {
                if (clonedBoard.canMoveStone(simulatedStone, state.lastDiceRoll)) {
                    clonedBoard.updateStonePosition(simulatedStone, state.lastDiceRoll);
                    possibleMoves.add(nextState);
                }
            }
        }
        return possibleMoves;
    }

    private void initializeBoardState(LudoBoard board, GameState state) {
        for (Map.Entry<String, Stone[]> entry : state.stonePositions.entrySet()) {
            for (Stone stone : entry.getValue()) {
                if (stone.isTakenOut()) {
                    board.setStonePos(stone, stone.getJ(), stone.getI());
                }
            }
        }
    }


    private GameState simulateDiceRoll(GameState state, int roll) {
        GameState newState = state.cloneState();
        newState.lastDiceRoll = roll;
        return newState;
    }

    double evaluate(GameState state) {
        double score = 0;
        LudoBoard ludoBoard = new LudoBoard();
        for (Map.Entry<String, Stone[]> entry : state.stonePositions.entrySet()) {
            int value = entry.getKey().equals(state.currentPlayer) ? 1 : -1;
            for (Stone stone : entry.getValue()) {
                if (stone.isCompleted()) {
                    score += value * 100;
                } else if (isKillingMove(state, stone)) {
                    score += value * 90;
                } else if (!stone.isTakenOut() && state.lastDiceRoll == 6) {
                    score += value * 80;
                } else if (isInSafeZone(stone)) {
                    score += value * 70;
                } else if (isAvoidingDanger(state, stone)) {
                    score += value * 50;
                } else {
                    score += value * ludoBoard.calculateDistanceToEnd(stone);
                }
            }
        }
        return score;
    }

    private boolean isKillingMove(GameState state, Stone stone) {
        for (Stone[] enemyStones : state.stonePositions.values()) {
            if (!enemyStones[0].getColor().equals(stone.getColor())) {
                for (Stone enemyStone : enemyStones) {
                    if (enemyStone.isTakenOut() && enemyStone.getI() == stone.getI() && enemyStone.getJ() == stone.getJ()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean isInSafeZone(Stone stone) {
        int[][] safeZones = {{6, 1}, {2, 6}, {1, 8}, {6, 12}, {13, 6}, {8, 2}, {8, 13}, {12, 8}};
        for (int[] zone : safeZones) {
            if (stone.getI() == zone[0] && stone.getJ() == zone[1]) {
                return true;
            }
        }
        return false;
    }

    private boolean isAvoidingDanger(GameState state, Stone stone) {
        for (Stone[] enemyStones : state.stonePositions.values()) {
            if (!enemyStones[0].getColor().equals(stone.getColor())) {
                for (Stone enemyStone : enemyStones) {
                    if (enemyStone.isTakenOut() && Math.abs(enemyStone.getI() - stone.getI()) <= 2 && Math.abs(enemyStone.getJ() - stone.getJ()) <= 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

