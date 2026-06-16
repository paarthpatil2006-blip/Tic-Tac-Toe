package tictactoe.model;

// interface for the game
public interface Playable {

	public boolean makeMove(int row, int col);

	public boolean checkWin();

	public boolean isFull();

	public void reset();

}
