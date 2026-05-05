package org.example;
import java.util.Scanner;
public class Main {
        //UC4
        // Method to convert slot to row and column
        public static int[] convertSlot(int slot) {

            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            return new int[]{row, col}; // return both values
        }

        public static void main(String[] args) {

            int slot = 5; // Example input

            int[] position = convertSlot(slot);

            System.out.println("Slot: " + slot);
            System.out.println("Row: " + position[0]);
            System.out.println("Column: " + position[1]);
        }
    }