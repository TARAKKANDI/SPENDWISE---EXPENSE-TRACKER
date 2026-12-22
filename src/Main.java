
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        System.out.println("\n==================================");
        System.out.println("       SPENDWISE");
        System.out.println("   PERSONAL EXPENSE TRACKER");
        System.out.println("==================================");

        boolean running = true;

        while (running) {

            System.out.println("\n----------- MAIN MENU -----------");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Total Spending");
            System.out.println("5. Category Summary");
            System.out.println("6. Exit");
            System.out.println("---------------------------------");

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":

                    System.out.print("Enter amount: ");

                    try {
                        double amount = Double.parseDouble(
                            scanner.nextLine().trim()
                        );

                        if (!Double.isFinite(amount) || amount <= 0) {
                            System.out.println(
                                "Please enter a valid positive amount."
                            );
                            break;
                        }

                        System.out.print("Enter category: ");
                        String category = scanner.nextLine().trim();

                        System.out.print("Enter description: ");
                        String description = scanner.nextLine().trim();

                        if (category.isEmpty() || description.isEmpty()) {
                            System.out.println(
                                "Category and description cannot be empty."
                            );
                            break;
                        }

                        manager.addExpense(
                            amount, category, description
                        );

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Try again.");
                    }

                    break;

                case "2":

                    manager.viewExpenses();
                    break;

                case "3":

                    System.out.print("Enter Expense ID to delete: ");

                    try {
                        int id = Integer.parseInt(
                            scanner.nextLine().trim()
                        );

                        manager.deleteExpense(id);

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid ID.");
                    }

                    break;

                case "4":

                    manager.showTotal();
                    break;

                case "5":

                    manager.categorySummary();
                    break;

                case "6":

                    running = false;
                    System.out.println(
                        "\nThank you for using SpendWise!"
                    );

                    break;

                default:

                    System.out.println(
                        "\nInvalid choice. Please select 1-6."
                    );
            }
        }

        scanner.close();
    }
}