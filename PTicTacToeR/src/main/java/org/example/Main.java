package org.example;
import java.util.Scanner;

public class Main {

    // 1. Compare using charAt()
    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    // 2. Create substring using charAt()
    public static String createSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }
        return result;
    }

    // 3. Return char array without using toCharArray()
    public static char[] getCharArray(String text) {
        char[] arr = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            arr[i] = text.charAt(i);
        }
        return arr;
    }

    // Compare two char arrays
    public static boolean compareArrays(char[] a, char[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }

    // 4. Method to generate NullPointerException
    public static void generateException() {
        String text = null;
        System.out.println(text.length()); // Exception here
    }

    // Method to handle NullPointerException
    public static void handleException() {
        try {
            String text = null;
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Exception handled: " + e);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // --------- Program 1 ---------
        System.out.print("Enter first string: ");
        String s1 = sc.next();

        System.out.print("Enter second string: ");
        String s2 = sc.next();

        boolean result1 = compareStrings(s1, s2);
        boolean result2 = s1.equals(s2);

        System.out.println("Using charAt(): " + result1);
        System.out.println("Using equals(): " + result2);

        // --------- Program 2 ---------
        System.out.print("\nEnter a string: ");
        String text = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        String sub1 = createSubstring(text, start, end);
        String sub2 = text.substring(start, end);

        System.out.println("Using charAt(): " + sub1);
        System.out.println("Using substring(): " + sub2);
        System.out.println("Are equal: " + compareStrings(sub1, sub2));

        // --------- Program 3 ---------
        System.out.print("\nEnter string for char array: ");
        String arrText = sc.next();

        char[] arr1 = getCharArray(arrText);
        char[] arr2 = arrText.toCharArray();

        System.out.println("Arrays equal: " + compareArrays(arr1, arr2));

        // --------- Program 4 ---------
        System.out.println("\nGenerating Exception:");
        try {
            generateException();
        } catch (Exception e) {
            System.out.println("Caught in main: " + e);
        }

        System.out.println("Handling Exception:");
        handleException();

        sc.close();
    }
}

