package src;

import java.time.LocalDate;
import java.util.*;
import java.io.*;

public class ExpenseManager {
    private List<Expense> expenses;
    private FileHandler fileHandler;

    public ExpenseManager() {
        fileHandler = new FileHandler("data/expenses.txt");
        expenses = fileHandler.loadExpenses();
    }

    public void addExpense(String category, double amount, LocalDate date, String note) {
        Expense e = new Expense(category, amount, date, note);
        expenses.add(e);
        fileHandler.saveExpenses(expenses);
        System.out.println("✅ Expense added successfully!");
    }

    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("Category     | Amount     | Date         | Note");
        System.out.println("-------------------------------------------------------");
        for (Expense e : expenses)
            System.out.println(e);
    }

    public void showTotalByCategory(String category) {
        double total = expenses.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .mapToDouble(Expense::getAmount)
                .sum();
        System.out.println("💡 Total spent on " + category + ": ₹" + total);
    }

    public void showTotalSpent() {
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        System.out.println("💰 Total Expenses: ₹" + total);
    }
}
