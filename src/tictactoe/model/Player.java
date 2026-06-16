package tictactoe.model;

public class Player {

	private String name;
	private char symbol;
	private int score;

	// constructor
	public Player(String name, char symbol) {
		this.name = name;
		this.symbol = symbol;
		this.score = 0;
	}

	// another constructor (overloading)
	public Player(char symbol) {
		this.name = "Player";
		this.symbol = symbol;
		this.score = 0;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public char getSymbol() {
		return symbol;
	}

	public int getScore() {
		return score;
	}

	public void addScore() {
		score = score + 1;
	}

	public void resetScore() {
		score = 0;
	}

}
