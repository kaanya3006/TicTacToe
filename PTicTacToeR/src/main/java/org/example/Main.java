package org.example;
import java.util.Scanner;
public class Main {

    // ----------- BMI METHODS -----------

    // Calculate BMI + Status for one person
    public static String[] calculateBMI(double weight, double heightCm) {
        double heightM = heightCm / 100.0;
        double bmi = weight / (heightM * heightM);

        String status;
        if (bmi < 18.5) status = "Underweight";
        else if (bmi < 25) status = "Normal";
        else if (bmi < 30) status = "Overweight";
        else status = "Obese";

        return new String[]{
                String.valueOf(heightCm),
                String.valueOf(weight),
                String.format("%.2f", bmi),
                status
        };
    }

    // Process all persons
    public static String[][] processBMI(double[][] data) {
        String[][] result = new String[data.length][4];

        for (int i = 0; i < data.length; i++) {
            result[i] = calculateBMI(data[i][0], data[i][1]);
        }
        return result;
    }

    // Display table
    public static void displayBMI(String[][] table) {
        System.out.println("\nHeight(cm)\tWeight(kg)\tBMI\tStatus");
        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t\t" + table[i][1] + "\t\t" +
                    table[i][2] + "\t" + table[i][3]);
        }
    }

    // ----------- STRING METHODS -----------

    // Length without length()
    public static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (Exception e) {
        }
        return count;
    }

    // Unique characters
    public static char[] uniqueChars(String text) {
        int len = findLength(text);
        char[] temp = new char[len];
        int k = 0;

        for (int i = 0; i < len; i++) {
            char ch = text.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == ch) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                temp[k++] = ch;
            }
        }

        char[] result = new char[k];
        for (int i = 0; i < k; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    // First non-repeating character
    public static char firstNonRepeating(String text) {
        int[] freq = new int[256];
        int len = findLength(text);

        for (int i = 0; i < len; i++) {
            freq[text.charAt(i)]++;
        }

        for (int i = 0; i < len; i++) {
            if (freq[text.charAt(i)] == 1) {
                return text.charAt(i);
            }
        }
        return '\0';
    }

    // ----------- MAIN -----------

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // -------- BMI PART --------
        double[][] data = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            data[i][0] = sc.nextDouble();

            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            data[i][1] = sc.nextDouble();
        }

        String[][] bmiResult = processBMI(data);
        displayBMI(bmiResult);

        // -------- STRING PART --------
        sc.nextLine(); // clear buffer
        System.out.print("\nEnter a string: ");
        String text = sc.nextLine();

        // Unique characters
        char[] unique = uniqueChars(text);
        System.out.print("Unique characters: ");
        for (char c : unique) {
            System.out.print(c + " ");
        }

        // First non-repeating
        char result = firstNonRepeating(text);
        if (result != '\0') {
            System.out.println("\nFirst non-repeating character: " + result);
        } else {
            System.out.println("\nNo non-repeating character found");
        }

        sc.close();
    }
}