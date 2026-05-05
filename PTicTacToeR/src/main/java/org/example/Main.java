package org.example;
public class Main {

    public static void main(String[] args) {

        // Step 1: Create a 3x3 board using 2D array
        char[][] board = new char[3][3];

        // Step 2: Initialize the board with '-'
        for (int i = 0; i < 3; i++) {           // Outer loop → rows
            for (int j = 0; j < 3; j++) {       // Inner loop → columns
                board[i][j] = '-';
            }
        }

        // Step 3: Print the board
        System.out.println("Initial Tic-Tac-Toe Board:");

        for (int i = 0; i < 3; i++) {           // Loop through rows
            for (int j = 0; j < 3; j++) {       // Loop through columns
                System.out.print(board[i][j] + " ");
            }
            System.out.println();               // Move to next line after each row
        }
    }
}