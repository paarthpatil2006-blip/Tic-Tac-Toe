# Tic Tac Toe in Java

This is my mini project for java lab (ESL205).
I made a Tic Tac Toe game using Java Swing GUI.

## About the project

Two players can play tic tac toe on the same computer.
There are 3 rounds and whoever wins more rounds wins the match.

## OOP concepts I used

- Encapsulation - used private variables in Player class with getters setters
- Inheritance - Game class extends Board class
- Polymorphism - reset() method is overrided in Game class
- Abstraction - made a Playable interface
- Exception Handling - made InvalidMoveException for wrong moves
- Packages - made 3 packages (model, gui, exceptions)
- Constructor Overloading - Player class has 2 constructors

## How to run

first open cmd and go to the src folder then type this:

```
javac tictactoe/exceptions/*.java tictactoe/model/*.java tictactoe/gui/*.java tictactoe/Main.java
java tictactoe.Main
```

## Files

- Main.java - starting point
- Player.java - stores player name symbol and score
- Board.java - has the 3x3 grid and move logic
- Game.java - extends Board and handles rounds
- Playable.java - interface
- InvalidMoveException.java - custom exception
- GameWindow.java - the GUI window using Swing

## What I learned

I learned how to make GUI using JFrame and JButton.
I also learned about inheritance and interfaces in java.
Exception handling was new to me but I understood it by making custom exception.

Made by - [Your Name]
Class - FE Computer Engineering
College - FCRIT Vashi
