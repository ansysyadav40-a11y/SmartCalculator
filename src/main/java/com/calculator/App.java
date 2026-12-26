package com.calculator;

import java.util.Scanner;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== SMART CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Factorial");
            System.out.println("6. Prime Number");
            System.out.println("7. Fibonacci Series");
            System.out.println("8. Display Date and Time");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter two numbers: ");
                    double a = sc.nextDouble();
                    double b = sc.nextDouble();
                    System.out.println("Addition = " + (a + b));
                    break;

                case 2:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println("Subtraction = " + (a - b));
                    break;

                case 3:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    System.out.println("Multiplication = " + (a * b));
                    break;

                case 4:
                    System.out.print("Enter two numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();

                    if (b != 0) {
                        System.out.println("Division = " + (a / b));
                    } else {
                        System.out.println("Cannot divide by zero!");
                    }
                    break;

                case 5:
                    System.out.print("Enter a number: ");
                    int n = sc.nextInt();

                    if (n < 0 || n > 20) {
                        System.out.println("Enter a number between 0 and 20.");
                    } else {
                        long fact = 1;

                        for (int i = 1; i <= n; i++) {
                            fact *= i;
                        }

                        System.out.println("Factorial = " + fact);
                    }
                    break;

                case 6:
                    System.out.print("Enter a number: ");
                    n = sc.nextInt();

                    boolean prime = n >= 2;

                    for (int i = 2; i <= n / i; i++) {
                        if (n % i == 0) {
                            prime = false;
                            break;
                        }
                    }

                    System.out.println(prime ? "Prime Number" : "Not a Prime Number");
                    break;

                case 7:
                    System.out.print("Enter number of terms: ");
                    n = sc.nextInt();

                    if (n < 1 || n > 93) {
                        System.out.println("Enter terms between 1 and 93.");
                    } else {
                        long first = 0, second = 1;

                        for (int i = 1; i <= n; i++) {
                            System.out.print(first + " ");
                            long next = first + second;
                            first = second;
                            second = next;
                        }

                        System.out.println();
                    }
                    break;

                case 8:
                    DateTime now = DateTime.now();

                    String formatted = DateTimeFormat
                            .forPattern("dd-MM-yyyy HH:mm:ss")
                            .print(now);

                    System.out.println("Current Date and Time: " + formatted);
                    break;

                case 9:
                    System.out.println("Thank you for using Smart Calculator!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
