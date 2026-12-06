
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Transaction> transactions =
            new ArrayList<Transaction>();

    static ArrayList<String> budgets =
            new ArrayList<String>();

    static DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    static DateTimeFormatter inputDateFormatter =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    public static void main(String[] args) {

        loadTransactions();
        loadBudgets();

        int choice = 0;

        do {
            System.out.println("\n===== SPENDWISE =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Balance");
            System.out.println("5. Monthly Expense Summary");
            System.out.println("6. Category-wise Expense Analysis");
            System.out.println("7. Exit");
            System.out.println("8. Set Monthly Budget");
            System.out.println("9. View Budget Status");
            System.out.println("10. Search Transactions by Category");
            System.out.println("11. Filter Transactions by Type");
            System.out.println("12. Filter Transactions by Month");
            System.out.println("13. Search Transactions by Date Range");
            System.out.println("14. Delete Transaction");

            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    addTransaction("Income");
                    break;

                case 2:
                    addTransaction("Expense");
                    break;

                case 3:
                    viewTransactions();
                    break;

                case 4:
                    viewBalance();
                    break;

                case 5:
                    monthlyExpenseSummary();
                    break;

                case 6:
                    categoryWiseAnalysis();
                    break;

                case 7:
                    System.out.println("Thank you for using SpendWise!");
                    break;

                case 8:
                    setMonthlyBudget();
                    break;

                case 9:
                    viewBudgetStatus();
                    break;

                case 10:
                    searchByCategory();
                    break;

                case 11:
                    filterByType();
                    break;

                case 12:
                    filterByMonth();
                    break;

                case 13:
                    searchByDateRange();
                    break;

                case 14:
                    deleteTransaction();
                    break;

                default:
                    System.out.println(
                        "Invalid choice! Please choose 1-14."
                    );
            }

        } while (choice != 7);

        sc.close();
    }

    // Safe integer input
    static int readInt() {

        while (true) {

            if (!sc.hasNext()) {
                System.out.println("\nNo more input available. Exiting.");
                System.exit(0);
            }

            if (sc.hasNextInt()) {
                return sc.nextInt();
            }

            System.out.println(
                "Invalid input! Please enter a whole number."
            );

            sc.next();
            System.out.print("Try again: ");
        }
    }

    // Safe decimal input
    static double readDouble() {

        while (true) {

            if (!sc.hasNext()) {
                System.out.println("\nNo more input available. Exiting.");
                System.exit(0);
            }

            if (sc.hasNextDouble()) {

                double amount = sc.nextDouble();

                if (Double.isFinite(amount) && amount > 0) {
                    return amount;
                }

                System.out.println(
                    "Amount must be a valid number greater than zero."
                );

            } else {

                System.out.println(
                    "Invalid input! Please enter a valid amount."
                );

                sc.next();
            }

            System.out.print("Try again: ");
        }
    }

    // Validate month and year
    static boolean isValidMonthYear(int month, int year) {

        if (month < 1 || month > 12 || year < 1) {
            System.out.println("Invalid month or year!");
            return false;
        }

        return true;
    }

    // Load saved transactions
    static void loadTransactions() {

        try (BufferedReader br =
                new BufferedReader(new FileReader("transactions.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (!line.trim().isEmpty()) {

                    String[] data = line.split("\\|", -1);

                    if (data.length == 4) {

                        try {
                            Transaction t = new Transaction(
                                data[0],
                                Double.parseDouble(data[1]),
                                data[2],
                                data[3]
                            );

                            transactions.add(t);

                        } catch (NumberFormatException e) {
                            System.out.println(
                                "Skipping invalid transaction record."
                            );
                        }
                    }
                }
            }

            System.out.println("Previous transactions loaded!");

        } catch (IOException e) {

            System.out.println("No previous transactions found.");
        }
    }

    // Load saved budgets
    static void loadBudgets() {

        try (BufferedReader br =
                new BufferedReader(new FileReader("budget.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    budgets.add(line);
                }
            }

            System.out.println("Previous budgets loaded!");

        } catch (IOException e) {

            System.out.println("No previous budgets found.");
        }
    }

    // Add income or expense
    static void addTransaction(String type) {

        System.out.print("Enter " + type.toLowerCase() + " amount: ");
        double amount = readDouble();

        String category = "";

        if (type.equals("Income")) {

            System.out.println("\n--- INCOME CATEGORY ---");
            System.out.println("1. Salary");
            System.out.println("2. Business");
            System.out.println("3. Other");
            System.out.print("Choose category: ");

            int c = readInt();

            switch (c) {

                case 1:
                    category = "Salary";
                    break;

                case 2:
                    category = "Business";
                    break;

                case 3:
                    category = "Other";
                    break;

                default:
                    System.out.println(
                        "Invalid category! Transaction cancelled."
                    );
                    return;
            }

        } else {

            System.out.println("\n--- EXPENSE CATEGORY ---");
            System.out.println("1. Food");
            System.out.println("2. Travel");
            System.out.println("3. Shopping");
            System.out.println("4. Bills");
            System.out.println("5. Other");
            System.out.print("Choose category: ");

            int c = readInt();

            switch (c) {

                case 1:
                    category = "Food";
                    break;

                case 2:
                    category = "Travel";
                    break;

                case 3:
                    category = "Shopping";
                    break;

                case 4:
                    category = "Bills";
                    break;

                case 5:
                    category = "Other";
                    break;

                default:
                    System.out.println(
                        "Invalid category! Transaction cancelled."
                    );
                    return;
            }
        }

        LocalDate today = LocalDate.now();
        String date = today.format(formatter);

        Transaction t = new Transaction(
            type, amount, category, date
        );

        try (FileWriter fw =
                new FileWriter("transactions.txt", true)) {

            fw.write(t.toFileString() + System.lineSeparator());

            transactions.add(t);

            System.out.println(type + " added successfully!");
            System.out.println("Transaction saved!");

        } catch (IOException e) {

            System.out.println("Error saving transaction: " + e.getMessage());
        }
    }

    // View transaction history
    static void viewTransactions() {

        System.out.println("\n--- TRANSACTION HISTORY ---");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (int i = 0; i < transactions.size(); i++) {
            transactions.get(i).displayTransaction(i + 1);
        }
    }

    // View total income, expenses and balance
    static void viewBalance() {

        double income = 0;
        double expense = 0;

        for (Transaction t : transactions) {

            if (t.type.equals("Income")) {
                income += t.amount;

            } else if (t.type.equals("Expense")) {
                expense += t.amount;
            }
        }

        System.out.println("\n--- BALANCE SUMMARY ---");
        System.out.println("Total Income: Rs." + income);
        System.out.println("Total Expenses: Rs." + expense);
        System.out.println("Remaining Balance: Rs." + (income - expense));
    }

    // Monthly income and expense summary
    static void monthlyExpenseSummary() {

        System.out.print("Enter month (1-12): ");
        int month = readInt();

        System.out.print("Enter year: ");
        int year = readInt();

        if (!isValidMonthYear(month, year)) {
            return;
        }

        double income = 0;
        double expense = 0;

        for (Transaction t : transactions) {

            LocalDate date = LocalDate.parse(t.date, formatter);

            if (date.getMonthValue() == month &&
                date.getYear() == year) {

                if (t.type.equals("Income")) {
                    income += t.amount;

                } else if (t.type.equals("Expense")) {
                    expense += t.amount;
                }
            }
        }

        System.out.println("\n--- MONTHLY EXPENSE SUMMARY ---");
        System.out.println("Month: " + month + "/" + year);
        System.out.println("Total Income: Rs." + income);
        System.out.println("Total Expenses: Rs." + expense);
        System.out.println("Balance: Rs." + (income - expense));
    }

    // Category-wise expense analysis
    static void categoryWiseAnalysis() {

        System.out.print("Enter month (1-12): ");
        int month = readInt();

        System.out.print("Enter year: ");
        int year = readInt();

        if (!isValidMonthYear(month, year)) {
            return;
        }

        String[] categories = {
            "Food", "Travel", "Shopping", "Bills", "Other"
        };

        double[] totals = new double[5];
        double totalExpenses = 0;

        for (Transaction t : transactions) {

            if (t.type.equals("Expense")) {

                LocalDate date =
                        LocalDate.parse(t.date, formatter);

                if (date.getMonthValue() == month &&
                    date.getYear() == year) {

                    for (int i = 0; i < categories.length; i++) {

                        if (t.category.equals(categories[i])) {
                            totals[i] += t.amount;
                            break;
                        }
                    }

                    totalExpenses += t.amount;
                }
            }
        }

        System.out.println("\n--- CATEGORY-WISE EXPENSE ANALYSIS ---");
        System.out.println("Month: " + month + "/" + year);

        int highestIndex = 0;

        for (int i = 0; i < categories.length; i++) {

            System.out.println(
                categories[i] + ": Rs." + totals[i]
            );

            if (totals[i] > totals[highestIndex]) {
                highestIndex = i;
            }
        }

        System.out.println("------------------------------");
        System.out.println("Total Expenses: Rs." + totalExpenses);

        if (totalExpenses > 0) {

            double percentage =
                    (totals[highestIndex] / totalExpenses) * 100;

            System.out.println(
                "Highest Spending Category: " +
                categories[highestIndex]
            );

            System.out.printf(
                "Percentage of Total Expenses: %.2f%%%n",
                percentage
            );

        } else {

            System.out.println("No expenses found for this month.");
        }
    }

    // Set a monthly budget
    static void setMonthlyBudget() {

        System.out.print("Enter month (1-12): ");
        int month = readInt();

        System.out.print("Enter year: ");
        int year = readInt();

        if (!isValidMonthYear(month, year)) {
            return;
        }

        System.out.print("Enter monthly budget amount: ");
        double amount = readDouble();

        String newBudget =
                month + "|" + year + "|" + amount;

        boolean updated = false;

        for (int i = 0; i < budgets.size(); i++) {

            String[] data = budgets.get(i).split("\\|");

            int savedMonth = Integer.parseInt(data[0]);
            int savedYear = Integer.parseInt(data[1]);

            if (savedMonth == month && savedYear == year) {

                budgets.set(i, newBudget);
                updated = true;
                break;
            }
        }

        if (!updated) {
            budgets.add(newBudget);
        }

        saveBudgets();
    }

    // Save budgets permanently
    static void saveBudgets() {

        try (FileWriter fw = new FileWriter("budget.txt")) {

            for (String budget : budgets) {
                fw.write(budget + System.lineSeparator());
            }

            System.out.println("Monthly budget saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving budget: " + e.getMessage());
        }
    }

    // View monthly budget status
    static void viewBudgetStatus() {

        System.out.print("Enter month (1-12): ");
        int month = readInt();

        System.out.print("Enter year: ");
        int year = readInt();

        if (!isValidMonthYear(month, year)) {
            return;
        }

        double budgetAmount = -1;

        for (String record : budgets) {

            String[] data = record.split("\\|");

            if (data.length != 3) {
                continue;
            }

            int savedMonth = Integer.parseInt(data[0]);
            int savedYear = Integer.parseInt(data[1]);

            if (savedMonth == month && savedYear == year) {

                budgetAmount = Double.parseDouble(data[2]);
                break;
            }
        }

        if (budgetAmount == -1) {
            System.out.println("No budget set for this month.");
            return;
        }

        double totalExpenses = 0;

        for (Transaction t : transactions) {

            if (t.type.equals("Expense")) {

                LocalDate date =
                        LocalDate.parse(t.date, formatter);

                if (date.getMonthValue() == month &&
                    date.getYear() == year) {

                    totalExpenses += t.amount;
                }
            }
        }

        double remainingBudget =
                budgetAmount - totalExpenses;

        System.out.println("\n--- MONTHLY BUDGET STATUS ---");
        System.out.println("Month: " + month + "/" + year);
        System.out.println("Monthly Budget: Rs." + budgetAmount);
        System.out.println("Total Expenses: Rs." + totalExpenses);
        System.out.println("Remaining Budget: Rs." + remainingBudget);

        if (remainingBudget < 0) {

            System.out.println(
                "WARNING! You have exceeded your budget."
            );

        } else if (remainingBudget == 0) {

            System.out.println(
                "WARNING! You have reached your budget limit."
            );

        } else {

            System.out.println(
                "You are within your monthly budget."
            );
        }
    }

    // Search transactions by category
    static void searchByCategory() {

        System.out.print("Enter category to search: ");
        String category = sc.next();

        boolean found = false;
        int number = 1;

        System.out.println("\n--- CATEGORY SEARCH RESULTS ---");

        for (Transaction t : transactions) {

            if (t.category.equalsIgnoreCase(category)) {
                t.displayTransaction(number++);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No transactions found for this category."
            );
        }
    }

    // Filter transactions by type
    static void filterByType() {

        System.out.println("\n1. Income");
        System.out.println("2. Expense");
        System.out.print("Choose transaction type: ");

        int choice = readInt();

        String type;

        if (choice == 1) {
            type = "Income";

        } else if (choice == 2) {
            type = "Expense";

        } else {
            System.out.println("Invalid choice!");
            return;
        }

        boolean found = false;
        int number = 1;

        System.out.println(
            "\n--- " + type.toUpperCase() + " TRANSACTIONS ---"
        );

        for (Transaction t : transactions) {

            if (t.type.equals(type)) {
                t.displayTransaction(number++);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No " + type.toLowerCase() + " transactions found."
            );
        }
    }

    // Filter transactions by month and year
    static void filterByMonth() {

        System.out.print("Enter month (1-12): ");
        int month = readInt();

        System.out.print("Enter year: ");
        int year = readInt();

        if (!isValidMonthYear(month, year)) {
            return;
        }

        boolean found = false;
        int number = 1;

        System.out.println("\n--- MONTHLY TRANSACTIONS ---");
        System.out.println("Month: " + month + "/" + year);

        for (Transaction t : transactions) {

            LocalDate date = LocalDate.parse(t.date, formatter);

            if (date.getMonthValue() == month &&
                date.getYear() == year) {

                t.displayTransaction(number++);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No transactions found for this month."
            );
        }
    }

    // Search transactions between two dates
    static void searchByDateRange() {

        LocalDate startDate;
        LocalDate endDate;

        while (true) {

            System.out.print("Enter start date (dd-MM-yyyy): ");
            String startText = sc.next();

            try {
                startDate =
                        LocalDate.parse(startText, inputDateFormatter);
                break;

            } catch (DateTimeParseException e) {
                System.out.println(
                    "Invalid date! Please use dd-MM-yyyy format."
                );
            }
        }

        while (true) {

            System.out.print("Enter end date (dd-MM-yyyy): ");
            String endText = sc.next();

            try {
                endDate =
                        LocalDate.parse(endText, inputDateFormatter);

                if (endDate.isBefore(startDate)) {
                    System.out.println(
                        "End date cannot be earlier than start date."
                    );
                    continue;
                }

                break;

            } catch (DateTimeParseException e) {
                System.out.println(
                    "Invalid date! Please use dd-MM-yyyy format."
                );
            }
        }

        boolean found = false;
        int number = 1;

        System.out.println("\n--- TRANSACTIONS BETWEEN DATES ---");
        System.out.println(
            "From: " + startDate.format(formatter) +
            " To: " + endDate.format(formatter)
        );

        for (Transaction t : transactions) {

            LocalDate transactionDate =
                    LocalDate.parse(t.date, formatter);

            if (!transactionDate.isBefore(startDate) &&
                !transactionDate.isAfter(endDate)) {

                t.displayTransaction(number++);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No transactions found within this date range."
            );
        }
    }

    // Delete a transaction
    static void deleteTransaction() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions available to delete.");
            return;
        }

        viewTransactions();

        System.out.print("Enter transaction number to delete: ");
        int choice = readInt();

        if (choice < 1 || choice > transactions.size()) {
            System.out.println("Invalid transaction number!");
            return;
        }

        System.out.print("Are you sure you want to delete this transaction? (Y/N): ");
        String confirmation = sc.next();

        if (!confirmation.equalsIgnoreCase("Y")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        ArrayList<Transaction> updatedTransactions =
                new ArrayList<Transaction>(transactions);

        updatedTransactions.remove(choice - 1);

        try (FileWriter writer = new FileWriter("transactions.txt")) {

            for (Transaction t : updatedTransactions) {
                writer.write(
                    t.toFileString() + System.lineSeparator()
                );
            }

            transactions.clear();
            transactions.addAll(updatedTransactions);

            System.out.println("Transaction deleted successfully!");

        } catch (IOException e) {

            System.out.println(
                "Error deleting transaction: " + e.getMessage()
            );
        }
    }
}
