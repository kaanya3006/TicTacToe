package org.example;

public class Main {

    // UC10 - Check Draw
    public static boolean checkDraw(char[][] board) {

        // Traverse board to find any empty cell
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false; // move still possible
                }
            }
        }

        return true; // no empty cells → draw
    }

    public static void main(String[] args) {

        char[][] board = {
                {'X', 'O', 'X'},
                {'X', 'O', 'O'},
                {'O', 'X', 'X'}
        };

        if (checkDraw(board)) {
            System.out.println("It's a draw!");
        } else {
            System.out.println("Game still in progress");
        }
    }
}