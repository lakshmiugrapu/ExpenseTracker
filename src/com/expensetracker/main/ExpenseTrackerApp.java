package com.expensetracker.main;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.expensetracker.service.ExpenseService;

public class ExpenseTrackerApp {
    private static Scanner scanner = new Scanner(System.in);
    private static ExpenseService service = new ExpenseService();

    public static void main(String[] args) {
        System.out.println("Welcome to Expense Tracker Application");

        while (true) {
            showMenu();

            try {
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume leftover newline

                handleUserChoice(choice);
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number only.");
                scanner.nextLine(); // clear wrong input
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }

            System.out.println("----------------------------------");
        }
    }

    private static void showMenu() {
        System.out.println("\nExpense Tracker Menu:");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Expenses by Category");
        System.out.println("4. Calculate Total Expenses");
        System.out.println("5. Exit");
    }

    private static void handleUserChoice(int choice) {
        switch (choice) {
            case 1:
                String description = readStringInput("Enter description: ");
                double amount = readDoubleInput("Enter amount: ");
                String category = readStringInput("Enter category: ");

                service.addExpense(description, amount, category);
                break;

            case 2:
                service.viewAllExpenses();
                break;

            case 3:
                String searchCategory = readStringInput("Enter category: ");
                service.viewExpensesByCategory(searchCategory);
                break;

            case 4:
                double total = service.calculateTotalExpenses();
                System.out.println("Total Expenses: " + total);
                break;

            case 5:
                System.out.println("Exiting application...");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid menu choice. Please select between 1 and 5.");
        }
    }

    private static String readStringInput(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static double readDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = scanner.nextDouble();
                scanner.nextLine(); // consume newline

                if (value < 0) {
                    System.out.println("Amount cannot be negative. Please enter valid amount.");
                    continue;
                }

                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid amount. Please enter numbers only.");
                scanner.nextLine(); // clear wrong input
            }
        }
    }
}