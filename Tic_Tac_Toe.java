package com.TICTACTOEGame;

import java.util.Scanner;

public class Tic_Tac_Toe {

	static char[][] board = new char[3][3];
	static char player = 'S';

	
	static final String RED = "\u001B[31m";
	static final String BLUE = "\u001B[34m";
	static final String GREEN = "\u001B[32m";
	static final String YELLOW = "\u001B[33m";
	static final String PURPLE = "\u001B[35m";
	static final String CYAN = "\u001B[36m";
	static final String RESET = "\u001B[0m";
	static final String BOLD = "\u001B[1m";

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				board[i][j] = ' ';
			}
		}

		System.out.println(PURPLE + BOLD);
		System.out.println("********************************");
		System.out.println("       TIC TAC TOE GAME");
		System.out.println("********************************" + RESET);

		System.out.println(RED + "Player S : RED" + RESET);
		System.out.println(BLUE + "Player R : BLUE" + RESET);

		while (true) {

			printboard();

			System.out.println(YELLOW + "========================================" + RESET);

			if (player == 'S') {
				System.out.println(RED + BOLD + "Player S - Your Turn!" + RESET);
			} else {
				System.out.println(BLUE + BOLD + "Player R - Your Turn!" + RESET);
			}

			System.out.println(CYAN + "Please choose row (0-2):" + RESET);
			int row = sc.nextInt();

			System.out.println(CYAN + "Please choose col (0-2):" + RESET);
			int col = sc.nextInt();

			if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != ' ') {

				System.out.println(RED + BOLD + "Invalid move! Please choose again!" + RESET);
				continue;
			}

			board[row][col] = player;

			if (CheckWinner()) {

				printboard();

				System.out.println(GREEN + BOLD + "CONGRATULATIONS PLAYER " + player + " YOU WON THE GAME!" + RESET);

				break;
			}

			if (isBoardFull()) {

				printboard();

				System.out.println(YELLOW + BOLD + "GAME DRAW! BOTH PLAYERS ARE EQUAL!" + RESET);

				break;
			}

			player = (player == 'S') ? 'R' : 'S';
		}

		sc.close();
	}

	private static boolean isBoardFull() {

		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[i].length; j++) {

				if (board[i][j] == ' ') {
					return false;
				}
			}
		}

		return true;
	}

	private static boolean CheckWinner() {

		// Check rows
		for (int i = 0; i < board.length; i++) {

			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {

				return true;
			}
		}

		// Check columns
		for (int i = 0; i < board.length; i++) {

			if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {

				return true;
			}
		}

		// Check diagonal
		if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {

			return true;
		}

		// Check opposite diagonal
		if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {

			return true;
		}

		return false;
	}

	private static void printboard() {

		System.out.println(PURPLE + BOLD);
		System.out.println("       0   1   2");
		System.out.println("     +---+---+---+");

		for (int i = 0; i < board.length; i++) {

			System.out.print("  " + i + "  " + PURPLE + "| " + RESET);

			for (int j = 0; j < board[i].length; j++) {

				if (board[i][j] == 'S') {
					System.out.print(RED + BOLD + "S" + RESET);
				} else if (board[i][j] == 'R') {
					System.out.print(BLUE + BOLD + "R" + RESET);
				} else {
					System.out.print(" ");
				}
 
				System.out.print(PURPLE + " | " + RESET);
			}

			System.out.println();
			System.out.println(PURPLE + "     +---+---+---+" + RESET);
		}
	}
}

