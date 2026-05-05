package org.example;

public class Main {

    // UC5 - Validate Move
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Null check
        if (board == null) {
            return false;
        }

        // Boundary check (dynamic)
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            System.out.println("Out of bounds!");
            return false;
        }

        // Cell check
        if (board[row][col] != '-') {
            System.out.println("Cell already occupied!");
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        char[][] board = {
                {'X', '-', 'O'},
                {'-', 'X', '-'},
                {'-', '-', 'O'}
        };

        int row = 1;
        int col = 1;

        if (isValidMove(board, row, col)) {
            System.out.println("Move accepted");
        } else {
            System.out.println("Invalid move, try again");
        }
    }
}