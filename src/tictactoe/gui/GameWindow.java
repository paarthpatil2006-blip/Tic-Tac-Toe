package tictactoe.gui;

import tictactoe.model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameWindow extends JFrame {

	Game game;

	JButton btn00, btn01, btn02;
	JButton btn10, btn11, btn12;
	JButton btn20, btn21, btn22;

	JLabel statusLabel;
	JLabel scoreLabel;
	JLabel roundLabel;

	JButton resetBtn;
	JButton newGameBtn;

	public GameWindow(String name1, String name2) {

		Player p1 = new Player(name1, 'X');
		Player p2 = new Player(name2, 'O');
		game = new Game(p1, p2);

		setTitle("Tic Tac Toe");
		setSize(400, 500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		setResizable(false);

		// title label
		JLabel titleLabel = new JLabel("TIC TAC TOE");
		titleLabel.setBounds(120, 10, 200, 30);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		add(titleLabel);

		// round label
		roundLabel = new JLabel("Round: 1 / 3");
		roundLabel.setBounds(150, 40, 150, 25);
		roundLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		add(roundLabel);

		// score label
		scoreLabel = new JLabel(name1 + ": 0     " + name2 + ": 0");
		scoreLabel.setBounds(80, 65, 300, 25);
		scoreLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		add(scoreLabel);

		// board buttons
		btn00 = makeButton(0, 0);
		btn01 = makeButton(0, 1);
		btn02 = makeButton(0, 2);
		btn10 = makeButton(1, 0);
		btn11 = makeButton(1, 1);
		btn12 = makeButton(1, 2);
		btn20 = makeButton(2, 0);
		btn21 = makeButton(2, 1);
		btn22 = makeButton(2, 2);

		add(btn00); add(btn01); add(btn02);
		add(btn10); add(btn11); add(btn12);
		add(btn20); add(btn21); add(btn22);

		// status label
		statusLabel = new JLabel(name1 + "'s turn (X)");
		statusLabel.setBounds(100, 385, 250, 25);
		statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		add(statusLabel);

		// reset button
		resetBtn = new JButton("Next Round");
		resetBtn.setBounds(60, 420, 120, 30);
		resetBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nextRound();
			}
		});
		add(resetBtn);

		// new game button
		newGameBtn = new JButton("New Game");
		newGameBtn.setBounds(210, 420, 120, 30);
		newGameBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showNameDialog();
			}
		});
		add(newGameBtn);

		setVisible(true);
	}

	JButton makeButton(int row, int col) {

		int x = 60 + col * 100;
		int y = 100 + row * 90;

		JButton b = new JButton("");
		b.setBounds(x, y, 85, 80);
		b.setFont(new Font("Arial", Font.BOLD, 36));

		b.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clickCell(row, col, b);
			}
		});

		return b;
	}

	void clickCell(int row, int col, JButton b) {

		if (!b.getText().equals("")) {
			return;
		}

		boolean moved = game.makeMove(row, col);

		if (moved == false) {
			return;
		}

		// update button text
		char sym = game.getCell(row, col);
		b.setText(String.valueOf(sym));

		if (sym == 'X') {
			b.setForeground(Color.BLUE);
		} else {
			b.setForeground(Color.RED);
		}

		// check if someone won
		if (game.getWinner() != null) {
			String winnerName = game.getWinner().getName();
			statusLabel.setText(winnerName + " wins this round!");
			scoreLabel.setText(game.getP1().getName() + ": " + game.getP1().getScore()
					+ "     " + game.getP2().getName() + ": " + game.getP2().getScore());
			disableAllButtons();

			if (game.allRoundsDone()) {
				JOptionPane.showMessageDialog(null, game.getFinalResult());
			}

		} else if (game.isFull()) {
			statusLabel.setText("Its a draw!");

		} else {
			String nextName = game.getCurrentPlayer().getName();
			char nextSym = game.getCurrentPlayer().getSymbol();
			statusLabel.setText(nextName + "'s turn (" + nextSym + ")");
		}
	}

	void disableAllButtons() {
		btn00.setEnabled(false); btn01.setEnabled(false); btn02.setEnabled(false);
		btn10.setEnabled(false); btn11.setEnabled(false); btn12.setEnabled(false);
		btn20.setEnabled(false); btn21.setEnabled(false); btn22.setEnabled(false);
	}

	void enableAllButtons() {
		btn00.setEnabled(true); btn01.setEnabled(true); btn02.setEnabled(true);
		btn10.setEnabled(true); btn11.setEnabled(true); btn12.setEnabled(true);
		btn20.setEnabled(true); btn21.setEnabled(true); btn22.setEnabled(true);
	}

	void clearAllButtons() {
		btn00.setText(""); btn01.setText(""); btn02.setText("");
		btn10.setText(""); btn11.setText(""); btn12.setText("");
		btn20.setText(""); btn21.setText(""); btn22.setText("");
	}

	void nextRound() {
		if (game.allRoundsDone()) {
			JOptionPane.showMessageDialog(null, "All rounds are done! Start new game.");
			return;
		}
		game.reset();
		clearAllButtons();
		enableAllButtons();
		roundLabel.setText("Round: " + game.getRound() + " / " + game.getTotalRounds());
		statusLabel.setText(game.getCurrentPlayer().getName() + "'s turn ("
				+ game.getCurrentPlayer().getSymbol() + ")");
	}

	// static method to show name entry dialog
	public static void showNameDialog() {

		JTextField field1 = new JTextField("Player1");
		JTextField field2 = new JTextField("Player2");

		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(4, 1));
		panel.add(new JLabel("Enter name for X player:"));
		panel.add(field1);
		panel.add(new JLabel("Enter name for O player:"));
		panel.add(field2);

		int result = JOptionPane.showConfirmDialog(null, panel, "Player Names",
				JOptionPane.OK_CANCEL_OPTION);

		if (result == JOptionPane.OK_OPTION) {
			String n1 = field1.getText();
			String n2 = field2.getText();
			if (n1.equals("") ) { n1 = "Player1"; }
			if (n2.equals("") ) { n2 = "Player2"; }
			new GameWindow(n1, n2);
		}
	}

}
