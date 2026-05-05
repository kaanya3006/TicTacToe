package org.example;

import java.util.Random;
import java.util.Scanner;

public class Main {

    // UC5
    public static boolean isValidMove(char[][] board, int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-';
    }

    // UC4
    public static int[] convertSlot(int slot) {
        return new int[]{(slot - 1) / 3, (slot - 1) % 3};
    }

    // UC6
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Print board
    public static void printBoard(char[][] board) {
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    // Check win
    public static boolean checkWin(char[][] b, char s) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == s && b[i][1] == s && b[i][2] == s) return true;
            if (b[0][i] == s && b[1][i] == s && b[2][i] == s) return true;
        }
        return (b[0][0] == s && b[1][1] == s && b[2][2] == s) ||
                (b[0][2] == s && b[1][1] == s && b[2][0] == s);
    }

    // Check draw
    public static boolean checkDraw(char[][] board) {
        for (char[] row : board)
            for (char cell : row)
                if (cell == '-') return false;
        return true;
    }

    // UC7
    public static void computerMove(char[][] board, char symbol) {
        Random rand = new Random();
        while (true) {
            int slot = rand.nextInt(9) + 1;
            int[] pos = convertSlot(slot);
            if (isValidMove(board, pos[0], pos[1])) {
                placeMove(board, pos[0], pos[1], symbol);
                System.out.println("Computer chose: " + slot);
                break;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };

        char currentPlayer = 'X';
        boolean gameOver = false;

        while (!gameOver) {

            printBoard(board);

            if (currentPlayer == 'X') {
                System.out.print("Enter slot (1-9): ");
                int slot = sc.nextInt();
                int[] pos = convertSlot(slot);

                if (isValidMove(board, pos[0], pos[1])) {
                    placeMove(board, pos[0], pos[1], 'X');
                } else {
                    System.out.println("Invalid move!");
                    continue;
                }

            } else {
                computerMove(board, 'O');
            }

            // Check win/draw
            if (checkWin(board, currentPlayer)) {
                printBoard(board);
                System.out.println(currentPlayer + " wins!");
                gameOver = true;
            } else if (checkDraw(board)) {
                printBoard(board);
                System.out.println("It's a draw!");
                gameOver = true;
            }

            // Switch turn
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }
}