

import java.time.LocalDate;

public class Expense {

    private int id;
    private double amount;
    private String category;
    private String description;
    private LocalDate date;

    public Expense(int id, double amount, String category,
                   String description, LocalDate date) {

        this.id = id;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void displayExpense() {

        System.out.printf(
            "%-5d %-12s %-15s %-20s ₹%.2f%n",
            id, date, category, description, amount
        );
    }
}