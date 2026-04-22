package com.expensetracker.service;

import com.expensetracker.model.Expense;

public class ExpenseService {
    private Expense[] expenses = new Expense[100];
    private int count = 0;

    public void addExpense(String description, double amount, String category) {
        if (count >= expenses.length) {
            System.out.println("Expense limit reached. Cannot add more than 100 expenses.");
            return;
        }

        Expense expense = new Expense(description, amount, category);
        expenses[count] = expense;
        count++;

        System.out.println("Expense added successfully.");
    }

    public void viewAllExpenses() {
        if (count == 0) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("All Expenses:");
        for (int i = 0; i < count; i++) {
            System.out.println(expenses[i]);
        }
    }

    public void viewExpensesByCategory(String category) {
        boolean found = false;

        System.out.println("Expenses in category '" + category + "':");
        for (int i = 0; i < count; i++) {
            if (expenses[i].getCategory().equalsIgnoreCase(category)) {
                System.out.println(expenses[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }

    public double calculateTotalExpenses() {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total = total + expenses[i].getAmount();
        }

        return total;
    }

    public int getCount() {
        return count;
    }
}