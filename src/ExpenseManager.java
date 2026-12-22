
import java.sql.*;
import java.time.LocalDate;

public class ExpenseManager {

    private static final String URL = "jdbc:sqlite:spendwise.db";

    // Database connection
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Create database and table
    public ExpenseManager() {

        String sql = """
            CREATE TABLE IF NOT EXISTS expenses (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                amount REAL NOT NULL,
                category TEXT NOT NULL,
                description TEXT,
                expense_date TEXT NOT NULL
            )
            """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Database connected successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Add expense
    public void addExpense(double amount, String category,
                           String description) {

        String sql = """
            INSERT INTO expenses
            (amount, category, description, expense_date)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, amount);
            pstmt.setString(2, category);
            pstmt.setString(3, description);
            pstmt.setString(4, LocalDate.now().toString());

            pstmt.executeUpdate();

            System.out.println("\nExpense added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding expense: " + e.getMessage());
        }
    }

    // View all expenses
    public void viewExpenses() {

        String sql = "SELECT * FROM expenses ORDER BY id";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--------------- ALL EXPENSES ---------------");

            System.out.printf(
                "%-5s %-12s %-15s %-20s %s%n",
                "ID", "DATE", "CATEGORY", "DESCRIPTION", "AMOUNT"
            );

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.printf(
                    "%-5d %-12s %-15s %-20s ₹%.2f%n",
                    rs.getInt("id"),
                    rs.getString("expense_date"),
                    rs.getString("category"),
                    rs.getString("description"),
                    rs.getDouble("amount")
                );
            }

            if (!found) {
                System.out.println("No expenses recorded yet.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing expenses: " + e.getMessage());
        }
    }

    // Delete expense
    public void deleteExpense(int id) {

        String sql = "DELETE FROM expenses WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("\nExpense deleted successfully!");
            } else {
                System.out.println("\nExpense ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting expense: " + e.getMessage());
        }
    }

    // Total spending
    public void showTotal() {

        String sql = "SELECT COALESCE(SUM(amount), 0) AS total FROM expenses";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            double total = rs.getDouble("total");

            System.out.printf(
                "\nTotal Spending: ₹%.2f%n", total
            );

        } catch (SQLException e) {
            System.out.println("Error calculating total: " + e.getMessage());
        }
    }

    // Category summary
    public void categorySummary() {

        String sql = """
            SELECT category, SUM(amount) AS total
            FROM expenses
            GROUP BY category
            ORDER BY category
            """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n------- CATEGORY SUMMARY -------");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.printf(
                    "%-15s ₹%.2f%n",
                    rs.getString("category"),
                    rs.getDouble("total")
                );
            }

            if (!found) {
                System.out.println("No expenses available.");
            }

        } catch (SQLException e) {
            System.out.println("Error generating summary: " + e.getMessage());
        }
    }
}
