/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.TicTacToe;

/*
 * Topic: Design a Tic-Tac-Toe game.
 * Problem: Let players make moves on a 3x3 board, reject invalid moves, and detect a winner.
 * Core Entities: TicTacToeBoard and player symbols.
 * Important 1: Validate board boundaries and occupied cells before updating the board state.
 * Important 2: In interviews, discuss generic board size, win optimization, and multiplayer turn management.
 * Interview Focus: This is one of the most common beginner design exercises because the rules are easy but the modeling still matters.
 */
import java.util.Arrays;

public class TicTacToeDemo {
    public static void main(String[] args) {
        TicTacToeBoard board = new TicTacToeBoard(3);

        board.move(0, 0, 'X');
        board.move(1, 1, 'O');
        board.move(0, 1, 'X');
        board.move(2, 2, 'O');
        board.move(0, 2, 'X');

        board.printBoard();
        System.out.println("Winner: " + board.findWinner());
    }
}

class TicTacToeBoard {
    private final char[][] board;

    TicTacToeBoard(int size) {
        board = new char[size][size];
        for (char[] row : board) {
            Arrays.fill(row, '-');
        }
    }

    public boolean move(int row, int column, char symbol) {
        if (row < 0 || column < 0 || row >= board.length || column >= board.length || board[row][column] != '-') {
            return false;
        }
        board[row][column] = symbol;
        return true;
    }

    public Character findWinner() {
        for (int row = 0; row < board.length; row++) {
            if (board[row][0] != '-' && board[row][0] == board[row][1] && board[row][1] == board[row][2]) {
                return board[row][0];
            }
        }

        for (int column = 0; column < board.length; column++) {
            if (board[0][column] != '-' && board[0][column] == board[1][column] && board[1][column] == board[2][column]) {
                return board[0][column];
            }
        }

        if (board[0][0] != '-' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }
        if (board[0][2] != '-' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }
        return null;
    }

    public void printBoard() {
        for (char[] row : board) {
            System.out.println(Arrays.toString(row));
        }
    }
}
