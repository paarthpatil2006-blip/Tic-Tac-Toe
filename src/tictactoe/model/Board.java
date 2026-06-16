package tictactoe.model;

import tictactoe.exceptions.InvalidMoveException;

public class Board implements Playable {

	char[][] grid;
	int size;
	Player p1;
	Player p2;
	Player currentPlayer;
	Player winner;
	int moveCount;

	public Board(Player p1, Player p2) {
		this.p1 = p1;
		this.p2 = p2;
		this.size = 3;
		this.grid = new char[3][3];
		this.currentPlayer = p1;
		this.winner = null;
		this.moveCount = 0;

		// fill grid with empty spaces
		int i = 0;
		while (i < 3) {
			int j = 0;
			while (j < 3) {
				grid[i][j] = ' ';
				j++;
			}
			i++;
		}
	}

	public boolean makeMove(int row, int col) {

		try {
			if (row < 0 || row > 2 || col < 0 || col > 2) {
				throw new InvalidMoveException("row or col is out of range");
			}
			if (grid[row][col] != ' ') {
				throw new InvalidMoveException("this cell is already used");
			}
		} catch (InvalidMoveException e) {
			System.out.println("Error: " + e.getMessage());
			return false;
		}

		grid[row][col] = currentPlayer.getSymbol();
		moveCount++;

		if (checkWin() == true) {
			winner = currentPlayer;
			currentPlayer.addScore();
			return true;
		}

		// switch player
		if (currentPlayer == p1) {
			currentPlayer = p2;
		} else {
			currentPlayer = p1;
		}

		return true;
	}

	public boolean checkWin() {

		char s = currentPlayer.getSymbol();

		// check rows
		if (grid[0][0] == s && grid[0][1] == s && grid[0][2] == s) return true;
		if (grid[1][0] == s && grid[1][1] == s && grid[1][2] == s) return true;
		if (grid[2][0] == s && grid[2][1] == s && grid[2][2] == s) return true;

		// check cols
		if (grid[0][0] == s && grid[1][0] == s && grid[2][0] == s) return true;
		if (grid[0][1] == s && grid[1][1] == s && grid[2][1] == s) return true;
		if (grid[0][2] == s && grid[1][2] == s && grid[2][2] == s) return true;

		// check diagonal
		if (grid[0][0] == s && grid[1][1] == s && grid[2][2] == s) return true;
		if (grid[0][2] == s && grid[1][1] == s && grid[2][0] == s) return true;

		return false;
	}

	public boolean isFull() {
		if (moveCount == 9) {
			return true;
		}
		return false;
	}

	public void reset() {
		int i = 0;
		while (i < 3) {
			int j = 0;
			while (j < 3) {
				grid[i][j] = ' ';
				j++;
			}
			i++;
		}
		moveCount = 0;
		winner = null;
		currentPlayer = p1;
	}

	public char getCell(int row, int col) {
		return grid[row][col];
	}

	public Player getCurrentPlayer() {
		return currentPlayer;
	}

	public Player getWinner() {
		return winner;
	}

	public Player getP1() {
		return p1;
	}

	public Player getP2() {
		return p2;
	}

}
