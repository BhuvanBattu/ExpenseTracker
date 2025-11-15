package src;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Total by Category");
            System.out.println("4. View Total Spent");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter note: ");
                    String note = sc.nextLine();
                    manager.addExpense(cat, amt, LocalDate.now(), note);
                }
                case 2 -> manager.viewAllExpenses();
                case 3 -> {
                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();
                    manager.showTotalByCategory(cat);
                }
                case 4 -> manager.showTotalSpent();
                case 5 -> {
                    System.out.println("👋 Exiting. Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
