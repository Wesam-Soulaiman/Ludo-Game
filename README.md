# Ludo Console Game

A Java console-based implementation of the classic **Ludo** board game. The project supports 2 to 4 total players, including both human players and computer-controlled bots. The bot uses an **Expectiminimax** strategy to evaluate possible moves under dice randomness.

## Features

- Console-based Ludo board rendered with text and ANSI colors.
- Supports 2 to 4 total players.
- Supports human players and AI bot players.
- Dice rolling system with values from 1 to 6.
- Standard Ludo movement logic:
  - A stone can leave home only after rolling a 6.
  - Stones move across color-specific paths.
  - Stones can capture enemy stones.
  - Safe zones protect stones from being captured.
  - A player wins when all four stones reach the final position.
- Extra turn logic when:
  - The player rolls a 6.
  - The player captures an enemy stone.
  - The player completes a stone.
- AI bot decision-making using Expectiminimax with heuristic evaluation.

## Technologies Used

- **Java**
- **Object-Oriented Programming**
- **Console Input/Output**
- **Random Dice Generation**
- **Expectiminimax Algorithm** for bot decision-making

## Project Structure

```text
LudoMain/
├── src/
│   ├── Main.java        # Entry point and game loop
│   ├── LudoBoard.java   # Board rendering, movement rules, captures, safe zones
│   ├── LudoBot.java     # AI bot using Expectiminimax
│   ├── GameState.java   # Represents a simulated game state for the bot
│   ├── Player.java      # Player data, dice roll, stones, turn state
│   ├── Stone.java       # Stone position and status
│   └── Dice.java        # Dice rolling logic
├── .gitignore
└── README.md
```

## How to Run

### Option 1: Run with IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA.
2. Make sure the `src` folder is marked as the source folder.
3. Open `src/Main.java`.
4. Run the `main` method.

### Option 2: Run from Terminal

From the project root folder, compile the source files:

```bash
javac -d out src/*.java
```

Then run the game:

```bash
java -cp out Main
```

## How to Play

When the game starts, enter the number of human players and the number of bots.

Example:

```text
2 1
```

This means:

- 2 human players
- 1 bot player
- 3 total players

During a human turn:

1. Press `r` to roll the dice.
2. Use one of the following commands:

```text
t <stone-number>
```

Takes a stone out of the home area. This is only allowed when the player rolls a 6.

```text
m <stone-number>
```

Moves an already active stone by the dice value.

Example:

```text
r
m 2
```

This rolls the dice and moves stone number 2.

## Main Classes Explanation

### Main.java

Controls the flow of the game. It initializes players, starts the board, handles turns, reads user commands, and checks the winning condition.

### LudoBoard.java

Contains the main board logic. It stores the board layout, player paths, stone positions, safe zones, movement validation, captures, and board printing.

### LudoBot.java

Controls the AI player. It generates possible moves and chooses the best move using the Expectiminimax algorithm. The bot evaluates moves based on reaching the end, capturing enemies, staying safe, and avoiding danger.

### GameState.java

Represents a copy of the current game state. It is used by the bot to simulate future moves without directly changing the real board.

### Player.java

Represents a player. It stores the player color, stones, dice result, bot/human type, and turn-related flags.

### Stone.java

Represents one Ludo stone. It stores the stone number, color, board position, whether it is active, and whether it has completed the path.

### Dice.java

Generates a random number between 1 and 6.

## Notes

- The game is fully console-based and does not include a graphical user interface.
- ANSI colors are used in the terminal. Some terminals may display the board without colors.
- The project does not require external libraries.

## Author

This project was created as a Java implementation of the Ludo board game with bot support and game-state simulation.
