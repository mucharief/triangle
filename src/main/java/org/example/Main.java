package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        System.out.println("Enter integer (or type 'quit' to exit)");
        while (!input.equals("quit")) {
            System.out.print("Input: ");
            input = scanner.next();
            if (input.equals("quit")) continue;
            try {
                int rows = Integer.parseInt(input);
                for(int i = 0; i < rows; i++) {
                    for (int j = 0; j < rows-i-1; j++) {
                        System.out.print(" ");
                    }

                    for (int k = 0; k <= i; k++) {
                        System.out.print(getChar(i, k));
                        if (k < i) System.out.print(" ");
                    }
                    System.out.println();

                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: " + input + " cannot be parsed to an integer.");
            }
        }

    }

    public static String getChar(int i, int k) {
        if (k == 0 || k == i) {
            return "+";
        }
        if (k == 1 || k == i - 1) {
            return "o";
        }
        return getChar(i - 4, k - 2);
    }
}