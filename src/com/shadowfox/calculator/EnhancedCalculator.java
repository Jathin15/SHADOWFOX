package com.shadowfox.calculator;

import java.util.Scanner;

public class EnhancedCalculator {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Enhanced Calculator ---");
            System.out.println("1. Arithmetic Operations");
            System.out.println("2. Scientific Operations");
            System.out.println("3. Unit Conversion");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); // Clear invalid input
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    performArithmeticOP();
                    break;
                case 2:
                    performScientificOP();
                    break;
                case 3:
                    performConversionOP();
                    break;
                case 4:
                    System.out.println("Goodbye!,exited calculator...come back soon");
                    break;
                default:
                    System.out.println("Enter a valid choice among the options above");
            }
        } while (choice != 4);
    }

    // Arithmetic Operations
    public static void performArithmeticOP() {
        System.out.println("\n--- Arithmetic Operations ---");
        System.out.print("Enter the number of inputs for the operations ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Give atleast 2 numbers to perform any operation");
            return;
        }

        double[] numbers = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextDouble();
        }

        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);
        double result = numbers[0];

        for (int i = 1; i < n; i++) {
            switch (op) {
                case '+':
                    result += numbers[i];
                    break;
                case '-':
                    result -= numbers[i];
                    break;
                case '*':
                    result *= numbers[i];
                    break;
                case '/':
                    if (numbers[i] == 0) {
                        System.out.println("Error: Cannot divide by zero at step " + (i + 1));
                        return;
                    }
                    result /= numbers[i];
                    break;
                default:
                    System.out.println("Invalid operator.");
                    return;
            }
        }

        System.out.println("Result: " + result);
    }

    // Scientific Functions
    public static void performScientificOP() {
        System.out.println("\n--- Scientific Functions ---");
        System.out.println("1. Square Root");
        System.out.println("2. Power (x^y)");
        System.out.print("Choose function: ");
        int option = sc.nextInt();

        switch (option) {
            case 1:
                System.out.print("Enter number: ");
                double num = sc.nextDouble();
                System.out.println("Square root: " + Math.sqrt(num));
                break;
            case 2:
                System.out.print("Enter base: ");
                double base = sc.nextDouble();
                System.out.print("Enter exponent: ");
                double exp = sc.nextDouble();
                System.out.println("Result: " + Math.pow(base, exp));
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // Unit Conversions
    public static void performConversionOP() {
        System.out.println("\n--- Unit Conversions ---");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. USD to INR (Assume 1 USD = 83 INR)");
        System.out.println("4. INR to USD");
        System.out.print("Choose option: ");
        int option = sc.nextInt();

        switch (option) {
            case 1:
                System.out.print("Enter Celsius: ");
                double c = sc.nextDouble();
                System.out.println("Fahrenheit: " + ((c * 9 / 5) + 32));
                break;
            case 2:
                System.out.print("Enter Fahrenheit: ");
                double f = sc.nextDouble();
                System.out.println("Celsius: " + ((f - 32) * 5 / 9));
                break;
            case 3:
                System.out.print("Enter USD: ");
                double usd = sc.nextDouble();
                System.out.println("INR: ₹" + (usd * 83));
                break;
            case 4:
                System.out.print("Enter INR: ");
                double inr = sc.nextDouble();
                System.out.println("USD: $" + (inr / 83));
                break;
            default:
                System.out.println("No conversion type..");
        }
    }
}
