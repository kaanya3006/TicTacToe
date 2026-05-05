package org.example;
import java.util.Scanner;
public class Main {

        // Method to get slot number from user
        public static int getSlot() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter slot number (1-9): ");
            int slot = sc.nextInt();

            return slot; // Return the entered value
        }

        public static void main(String[] args) {

            int userSlot = getSlot(); // Call method

            System.out.println("You selected slot: " + userSlot);
        }
    }