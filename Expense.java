package src;

import java.io.Serializable;
import java.time.LocalDate;

public class Expense implements Serializable {
    private String category;
    private double amount;
    private LocalDate date;
    private String note;

    public Expense(String category, double amount, LocalDate date, String note) {
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.note = note;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getNote() {
        return note;
    }

    @Override
    public String toString() {
        return String.format("%-12s | %-10.2f | %-12s | %s", 
                             category, amount, date, note);
    }
}
