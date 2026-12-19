package com.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("===== Java Calculator =====");

        while (true) {
            System.out.println();
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            int choice = sc.nextInt();

            if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            }

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice, try again.");
                continue;
            }

            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Result: " + calc.add(a, b));
                    break;
                case 2:
                    System.out.println("Result: " + calc.subtract(a, b));
                    break;
                case 3:
                    System.out.println("Result: " + calc.multiply(a, b));
                    break;
            }
        }
        sc.close();
    }
}