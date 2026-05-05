package org.example;
import java.util.Scanner;
public class Main {

    // 1. Find length without using length()
    public static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (Exception e) {
            // exception occurs when index goes out of bounds
        }
        return count;
    }

    // Count words (based on spaces)
    public static int countWords(String text) {
        int count = 1; // at least one word
        for (int i = 0; i < findLength(text); i++) {
            if (text.charAt(i) == ' ') {
                count++;
            }
        }
        return count;
    }

    // 2. Split using charAt()
    public static String[] splitText(String text) {
        int len = findLength(text);
        int words = countWords(text);

        int[] spaceIndex = new int[words + 1];
        spaceIndex[0] = -1;
        int k = 1;

        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndex[k++] = i;
            }
        }
        spaceIndex[k] = len;

        String[] result = new String[words];

        for (int i = 0; i < words; i++) {
            String temp = "";
            for (int j = spaceIndex[i] + 1; j < spaceIndex[i + 1]; j++) {
                temp += text.charAt(j);
            }
            result[i] = temp;
        }
        return result;
    }

    // Compare two string arrays
    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }

    // 3.Create 2D array (word + length)
    public static String[][] wordWithLength(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // -------- Program 1 --------
        System.out.print("Enter a string: ");
        String text1 = sc.next();

        int len1 = findLength(text1);
        int len2 = text1.length();

        System.out.println("Length (without method): " + len1);
        System.out.println("Length (built-in): " + len2);

        // -------- Program 2 --------
        sc.nextLine(); // clear buffer
        System.out.print("\nEnter a sentence: ");
        String sentence = sc.nextLine();

        String[] customSplit = splitText(sentence);
        String[] builtInSplit = sentence.split(" ");

        System.out.println("Arrays equal: " + compareArrays(customSplit, builtInSplit));

        // -------- Program 3 --------
        String[][] table = wordWithLength(customSplit);

        System.out.println("\nWord\tLength");
        for (int i = 0; i < table.length; i++) {
            int length = Integer.parseInt(table[i][1]);
            System.out.println(table[i][0] + "\t" + length);
        }

        sc.close();
    }
}