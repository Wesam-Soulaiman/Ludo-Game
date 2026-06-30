import java.util.*;

public class Main {
    static final List<Player> players = new ArrayList<>();
    private static final LudoBot ai = new LudoBot();
    private static final String[] colors = { "Green", "Blue", "Red", "Yellow" };
    private static Player currentPlayer;
    private static LudoBoard ludoBoard;

    public static void main(String[] args) {
        initializePlayers();
        currentPlayer = players.get(0);
        ludoBoard = new LudoBoard();
        for (Player player : players) ludoBoard.initializeStones(player);
        playGame();
    }

    private static void initializePlayers() {
        System.out.print("Welcome! Choose number of players (2-4), followed by how many bots to add (0-4): ");
        Scanner scanner = new Scanner(System.in);

        boolean inputCorrect = false;

        while(!inputCorrect) {
            int numberOfPlayers = 0;
            int numberOfBots = 0;
            try {
                numberOfPlayers = scanner.nextInt();
                numberOfBots = scanner.nextInt();
            } catch(Exception ignored) {}

            if(numberOfPlayers + numberOfBots  >= 2 && numberOfPlayers + numberOfBots <= 4) {
                inputCorrect = true;
                for (int i = 0; i < numberOfPlayers; i++)
                    players.add(new Player(colors[i], false));
                for (int i = 0; i < numberOfBots; i++)
                    players.add(new Player(colors[numberOfPlayers + i], true));

                Collections.shuffle(players);
                for (Player player : players) System.out.println(player + " has joined the game.");
            } else {
                System.out.println("Wrong input. Type in the number of players (2-4).");
            }
        }
    }

    private static void playGame() {
        boolean gameFinished = false;
        Scanner scanner = new Scanner(System.in);

        while (!gameFinished) {
            ludoBoard.printBoard();
            if (!currentPlayer.isBot()) {
                System.out.println(currentPlayer + "'s turn. Roll the dice (press 'r').");
                String input = scanner.next();
                if (!input.equalsIgnoreCase("r")) {
                    System.out.println("Invalid input. Type 'r' to roll the dice.");
                    continue;
                }
                currentPlayer.rollDice();
                int diceRoll = currentPlayer.getNumberRolled();
                System.out.println(currentPlayer + " rolled a " + diceRoll);

                boolean movesArePossible = ludoBoard.areTherePossibleMoves(currentPlayer, currentPlayer.getNumberRolled());
                if(!movesArePossible) {
                    System.out.println("There are no possible moves. Moving on...");
                    setNextPlayer();
                    continue;
                }
                handleHumanTurn(scanner);
            } else {
                handleBotTurn();
            }
            if(currentPlayer.hasWon()) {
                System.out.println("Congratulations! " + currentPlayer + " has won the game!");
                gameFinished = true;
            }
        }
    }

    private static void handleHumanTurn(Scanner scanner) {
        System.out.println(currentPlayer + " has rolled " + currentPlayer.getNumberRolled() +
                ". Commands:\n" +
                "\"t (stone number)\" without the brackets to take a stone out of the home circle;\n" +
                "\"m (stone number)\" without the brackets to move a stone.");

        boolean isTurnComplete = false;
        while(!isTurnComplete) {
            String command = scanner.next();
            boolean commandSuccessful = false;

            if(command.equals("t")) {
                if(!currentPlayer.hasRolledSix()) {
                    System.out.println("Invalid move. Stones can be taken out only when a 6 has been rolled.");
                    continue;
                }
                int stoneNumber = scanner.nextInt() - 1;
                if(isInvalidStoneNumber(stoneNumber)) continue;
                Stone stone = currentPlayer.getStone(stoneNumber);
                commandSuccessful = ludoBoard.takenStoneOut(stone);
            } else if(command.equals("m")) {
                int stoneNumber = scanner.nextInt() - 1;
                if(isInvalidStoneNumber(stoneNumber)) continue;
                Stone stone = currentPlayer.getStone(stoneNumber);
                commandSuccessful = ludoBoard.moveStone(currentPlayer, stone, currentPlayer.getNumberRolled());
            } else {
                System.out.println("Invalid command. Try again.");
                continue;
            }
            if (commandSuccessful) {
                boolean extraTurn = (currentPlayer.hasRolledSix() || currentPlayer.didKill() || currentPlayer.isStoneComplete()) && currentPlayer.getConsecutiveTurns() < 3;

                if (extraTurn) {
                    System.out.println(currentPlayer + " gets an extra turn.");
                    currentPlayer.incrementConsecutiveTurns();
                    System.out.println(currentPlayer.getConsecutiveTurns());
                    return;
                }
                currentPlayer.resetConsecutiveTurns();
                setNextPlayer();
                isTurnComplete = true;
            } else System.out.println("Move cannot be completed. Try something else.");
        }
    }

    private static boolean isInvalidStoneNumber(int stoneNumber) {
        if(stoneNumber < 0 || stoneNumber > 3) {
            System.out.println("Wrong stone number!");
            return true;
        }
        return false;
    }

    private static void handleBotTurn() {
        System.out.println("(" + currentPlayer.getColor() + ") Bot is making a move...");
        currentPlayer.rollDice();
        int diceRoll = currentPlayer.getNumberRolled();
        System.out.println(currentPlayer + " rolled a " + diceRoll);
        GameState currentState = createCurrentGameState(currentPlayer.getColor(), diceRoll);

        System.out.println("Evaluating possible moves for bot using Expectiminimax...");
        List<GameState> possibleMoves = ai.getPossibleMoves(currentState);
        if (possibleMoves.isEmpty()) {
            System.out.println("No moves available for Bot.");
            setNextPlayer();
            return;
        }

        GameState bestMove = ai.chooseBestMove(currentState, 3);
        if (bestMove == null) {
            System.out.println("No moves available for Bot.");
            setNextPlayer();
            return;
        }

        Stone chosenStone = null;
        for (int i = 0; i < 4; i++) {
            Stone currentStone = currentPlayer.getStone(i);
            if (currentStone.isCompleted()) continue;

            Stone bestStateStone = bestMove.stonePositions.get(currentPlayer.getColor())[i];
            if (bestStateStone.isTakenOut() && !currentStone.isTakenOut()) {
                chosenStone = currentStone;
                ludoBoard.takenStoneOut(chosenStone);
                break;
            } else if (bestStateStone.getI() != currentStone.getI() || bestStateStone.getJ() != currentStone.getJ()) {
                chosenStone = currentStone;
                ludoBoard.moveStone(currentPlayer, chosenStone, diceRoll);
                break;
            }

        }

        if (chosenStone != null) {
            System.out.println("Bot chose to move stone " + chosenStone.getStoneNumber());
        } else {
            System.out.println("Bot failed to find a valid move.");
        }

        if (!((currentPlayer.hasRolledSix() || currentPlayer.didKill() || currentPlayer.isStoneComplete()) && currentPlayer.getConsecutiveTurns() <= 3)) setNextPlayer();
    }


    private static GameState createCurrentGameState(String currentPlayer, int diceRoll) {
        Map<String, Stone[]> positions = new HashMap<>();
        for (Player player : players) {
            positions.put(player.getColor(), player.stone);
        }
        return new GameState(positions, currentPlayer, diceRoll);
    }

    private static void setNextPlayer() {
        int nextPlayerIndex = (players.indexOf(currentPlayer) + 1) % players.size();
        currentPlayer = players.get(nextPlayerIndex);
    }
}
