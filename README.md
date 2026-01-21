# TicTacToe

A Java-based TicTacToe game supporting both human and automated players. This project was developed as part of Assignment 6.

## Features
- **Flexible Board Size**: Supports board sizes from 3x3 up to 10x10.
- **Game Modes**:
  - Two Human Players
  - Human vs Auto Player
  - Two Auto Players (Simulation)
- **Automated Players**: AI opponents that can play against you or each other.
- **Score Tracking**: Tracks wins for Player X and Player O.

## Prerequisites
- Java Development Kit (JDK) 8 or higher
- Apache Ant (for building the project)

## How to Build

The project uses Apache Ant for the build process.

1. Open a terminal in the project root directory.
2. Run the following command to compile the project:
   ```bash
   ant compile
   ```
3. To build the executable JAR file:
   ```bash
   ant jar
   ```
   This will create the JAR file at `build/dist/MyJavaProject.jar`.

## How to Run

After building the JAR file, you can run the game using:

```bash
java -jar build/dist/MyJavaProject.jar
```

### Usage
Upon running, you will be prompted to select the number of human players:
- `0`: Simulation (Auto vs Auto)
- `1`: Human vs Auto
- `2`: Human vs Human

Follow the on-screen prompts to play the game.

## Project Structure
- `src/tdd`: Source code files (`Main.java`, `TicTacToe.java`, `Board.java`, `Player.java`, `AutoPlayer.java`).
- `test`: Unit tests.
- `build.xml`: Ant build configuration.
- `lib`: Dependencies.

## Author
Roy Carmelli
ID: 323834515
