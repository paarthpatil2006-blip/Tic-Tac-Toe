package tictactoe.model;

// Game class extends Board
public class Game extends Board {

	int round;
	int totalRounds;

	public Game(Player p1, Player p2) {
		super(p1, p2);
		this.round = 1;
		this.totalRounds = 3;
	}

	// overriding reset method to also update round number
	public void reset() {
		super.reset();
		round++;
	}

	public int getRound() {
		return round;
	}

	public int getTotalRounds() {
		return totalRounds;
	}

	public boolean allRoundsDone() {
		if (round > totalRounds) {
			return true;
		}
		return false;
	}

	public String getFinalResult() {
		String result = "";
		if (p1.getScore() > p2.getScore()) {
			result = p1.getName() + " wins the match!";
		} else if (p2.getScore() > p1.getScore()) {
			result = p2.getName() + " wins the match!";
		} else {
			result = "Match is a draw!";
		}
		return result;
	}

}
