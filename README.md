# Ludo Game

A console-based **Ludo game** implemented in Java.
The project allows human players and computer-controlled bots to play Ludo from the terminal. It applies the main Ludo rules such as dice rolling, moving stones, leaving home with a six, capturing opponent stones, safe zones, extra turns, and winning when all stones reach the final destination.

The project also includes an AI bot that uses the **Expectiminimax algorithm** to choose the best possible move based on the current game state and dice randomness.

---

## Features

* Console-based Ludo gameplay.
* Supports 2 to 4 total players.
* Supports both human players and bot players.
* Dice system with random values from 1 to 6.
* Stones can leave the home area only when the player rolls a 6.
* Stones move through color-specific paths.
* Ability to capture opponent stones.
* Safe zones where stones cannot be captured.
* Extra turn when:

  * The player rolls a 6.
  * The player captures an opponent stone.
  * The player completes a stone.
* Winning condition when all four stones reach the final position.
* AI bot that makes decisions using the Expectiminimax algorithm.
* Object-oriented structure with separate classes for board, players, stones, dice, game state, and bot logic.

---

## Technologies Used

* Java
* Object-Oriented Programming
* Console Input/Output
* Random Dice Generation
* Game State Simulation
* Expectiminimax Algorithm

---

## Project Structure

```text
Ludo-Game/
├── src/
│   ├── Main.java        # Entry point and main game loop
│   ├── LudoBoard.java   # Board rendering, movement, captures, safe zones, and rules
│   ├── LudoBot.java     # Bot logic using Expectiminimax
│   ├── GameState.java   # Simulated game state used by the bot
│   ├── Player.java      # Player data, dice value, stones, and turn state
│   ├── Stone.java       # Stone position, status, and color
│   └── Dice.java        # Dice rolling logic
├── .gitignore
└── README.md
```

---

## How to Run

### Run with IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Open the `src` folder.
3. Open `Main.java`.
4. Run the `main` method.

---

### Run from Terminal

From the project root folder, compile the Java files:

```bash
javac -d out src/*.java
```

Then run the game:

```bash
java -cp out Main
```

---

## How to Play

When the game starts, enter the number of human players and bot players.

Example:

```text
2 1
```

This means:

* 2 human players
* 1 bot player
* 3 total players

During a human player's turn:

1. Type `r` to roll the dice.
2. Choose one of the available commands:

```text
t <stone-number>
```

This command takes a stone out of the home area.
It is only valid when the player rolls a 6.

```text
m <stone-number>
```

This command moves an active stone by the dice value.

Example:

```text
r
m 2
```

This rolls the dice and moves stone number 2.

---

## Main Classes

### Main.java

Contains the main program entry point.
It initializes the players, starts the game loop, handles user input, manages turns, and checks when a player wins.

### LudoBoard.java

Contains the main board logic.
It handles board rendering, player paths, valid movement, stone placement, captures, safe zones, and win checking.

### LudoBot.java

Contains the AI logic for bot players.
The bot generates possible moves and evaluates them using the Expectiminimax algorithm.

### GameState.java

Represents a simulated copy of the current game.
It is used by the bot to test possible future moves without changing the real board directly.

### Player.java

Represents a player in the game.
It stores player color, stones, dice result, bot/human type, and turn-related information.

### Stone.java

Represents a single Ludo stone.
It stores the stone number, color, current position, active status, and completion status.

### Dice.java

Handles dice rolling and returns a random number between 1 and 6.

---

## Bot Strategy

The bot uses the **Expectiminimax algorithm**, which is useful for games that include both decisions and randomness.

In this project:

* The bot checks the possible moves.
* It simulates future game states.
* It evaluates each move using a heuristic score.
* It chooses the move that gives the best expected result.

The evaluation considers factors such as:

* Moving stones closer to the finish.
* Capturing enemy stones.
* Keeping stones safe.
* Avoiding dangerous positions.
* Completing stones.

---

## Notes

* This project is fully console-based.
* It does not use any external libraries.
* ANSI colors are used in the terminal, so some terminals may display the board differently.
* The project focuses on applying Java OOP concepts and AI-based decision-making in a board game.

---

## Author

Created as a Java implementation of the Ludo board game with human players, bot players, and game-state simulation.
