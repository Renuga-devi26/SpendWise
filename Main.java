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

    static ArrayList<String> transactions = new ArrayList<String>();
    static ArrayList<String> budgets = new ArrayList<String>();

    static DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    static DateTimeFormatter inputDateFormatter =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    public static void main(String[] args) {

        loadTransactions();
        loadBudgets();

        int choice;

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

                default:
                    System.out.println("Invalid choice! Please choose 1-13.");
            }

        } while (choice != 7);

        sc.close();
    }

    // Version 8.0 - Safe integer input
    static int readInt() {

        while (true) {

            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.println(
                    "Invalid input! Please enter a whole number."
                );
                sc.next();
                System.out.print("Try again: ");
            }
        }
    }

    // Version 8.0 - Safe decimal input
    static double readDouble() {

        while (true) {

            if (sc.hasNextDouble()) {

                double amount = sc.nextDouble();

                if (Double.isFinite(amount) && amount > 0) {
                    return amount;
                } else {
                    System.out.println(
                        "Amount must be a valid number greater than zero."
                    );
                }

            } else {

                System.out.println(
                    "Invalid input! Please enter a valid amount."
                );

                sc.next();
            }

            System.out.print("Try again: ");
        }
    }

    // Version 8.0 - Validate month and year
    static boolean isValidMonthYear(int month, int year) {

        if (month < 1 || month > 12 || year < 1) {
            System.out.println("Invalid month or year!");
            return false;
        }

        return true;
    }

    // Load saved transactions
    static void loadTransactions() {

        try {
            BufferedReader br =
                    new BufferedReader(new FileReader("transactions.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    transactions.add(line);
                }
            }

            br.close();

            System.out.println("Previous transactions loaded!");

        } catch (IOException e) {

            System.out.println("No previous transactions found.");
        }
    }

    // Load saved budgets
    static void loadBudgets() {

        try {
            BufferedReader br =
                    new BufferedReader(new FileReader("budget.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    budgets.add(line);
                }
            }

            br.close();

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

        String record =
                type + "|" + amount + "|" + category + "|" + date;

        try {
            FileWriter fw =
                    new FileWriter("transactions.txt", true);

            fw.write(record + "\n");
            fw.close();

            transactions.add(record);

            System.out.println(type + " added successfully!");
            System.out.println("Transaction saved!");

        } catch (IOException e) {

            System.out.println("Error saving transaction.");
        }
    }

    // View transaction history
    static void viewTransactions() {

        System.out.println("\n--- TRANSACTION HISTORY ---");

        if (transactions.size() == 0) {

            System.out.println("No transactions found.");
            return;
        }

        for (int i = 0; i < transactions.size(); i++) {

            String[] data = transactions.get(i).split("\\|");

            System.out.println(
                (i + 1) + ". " + data[0] +
                " | Rs." + data[1] +
                " | Category: " + data[2] +
                " | Date: " + data[3]
            );
        }
    }

    // View total income, expenses and balance
    static void viewBalance() {

        double income = 0;
        double expense = 0;

        for (String record : transactions) {

            String[] data = record.split("\\|");
            double amount = Double.parseDouble(data[1]);

            if (data[0].equals("Income")) {
                income += amount;

            } else if (data[0].equals("Expense")) {
                expense += amount;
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

        for (String record : transactions) {

            String[] data = record.split("\\|");

            LocalDate date = LocalDate.parse(data[3], formatter);

            if (date.getMonthValue() == month &&
                date.getYear() == year) {

                double amount = Double.parseDouble(data[1]);

                if (data[0].equals("Income")) {
                    income += amount;

                } else if (data[0].equals("Expense")) {
                    expense += amount;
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

        for (String record : transactions) {

            String[] data = record.split("\\|");

            if (data[0].equals("Expense")) {

                LocalDate date =
                        LocalDate.parse(data[3], formatter);

                if (date.getMonthValue() == month &&
                    date.getYear() == year) {

                    double amount =
                            Double.parseDouble(data[1]);

                    String category = data[2];

                    for (int i = 0; i < categories.length; i++) {

                        if (category.equals(categories[i])) {
                            totals[i] += amount;
                            break;
                        }
                    }

                    totalExpenses += amount;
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

        System.out.println("Monthly budget saved successfully!");
    }

    // Save budgets permanently
    static void saveBudgets() {

        try {
            FileWriter fw = new FileWriter("budget.txt");

            for (String budget : budgets) {
                fw.write(budget + "\n");
            }

            fw.close();

        } catch (IOException e) {

            System.out.println("Error saving budget.");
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

        for (String record : transactions) {

            String[] data = record.split("\\|");

            if (data[0].equals("Expense")) {

                LocalDate date =
                        LocalDate.parse(data[3], formatter);

                if (date.getMonthValue() == month &&
                    date.getYear() == year) {

                    totalExpenses += Double.parseDouble(data[1]);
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

    // Version 7.0 - Search transactions by category
    static void searchByCategory() {

        System.out.print("Enter category to search: ");
        String category = sc.next();

        boolean found = false;

        System.out.println("\n--- CATEGORY SEARCH RESULTS ---");

        for (String record : transactions) {

            String[] data = record.split("\\|");

            if (data[2].equalsIgnoreCase(category)) {

                System.out.println(
                    data[0] + " | Rs." + data[1] +
                    " | Category: " + data[2] +
                    " | Date: " + data[3]
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                "No transactions found for this category."
            );
        }
    }

    // Version 7.0 - Filter transactions by type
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

        System.out.println(
            "\n--- " + type.toUpperCase() + " TRANSACTIONS ---"
        );

        for (String record : transactions) {

            String[] data = record.split("\\|");

            if (data[0].equals(type)) {

                System.out.println(
                    data[0] + " | Rs." + data[1] +
                    " | Category: " + data[2] +
                    " | Date: " + data[3]
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                "No " + type.toLowerCase() +
                " transactions found."
            );
        }
    }

    // Version 7.0 - Filter transactions by month and year
    static void filterByMonth() {

        System.out.print("Enter month (1-12): ");
        int month = readInt();

        System.out.print("Enter year: ");
        int year = readInt();

        if (!isValidMonthYear(month, year)) {
            return;
        }

        boolean found = false;

        System.out.println("\n--- MONTHLY TRANSACTIONS ---");
        System.out.println("Month: " + month + "/" + year);

        for (String record : transactions) {

            String[] data = record.split("\\|");

            LocalDate date =
                    LocalDate.parse(data[3], formatter);

            if (date.getMonthValue() == month &&
                date.getYear() == year) {

                System.out.println(
                    data[0] + " | Rs." + data[1] +
                    " | Category: " + data[2] +
                    " | Date: " + data[3]
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                "No transactions found for this month."
            );
        }
    }

    // Version 9.0 - Search transactions between two dates (inclusive)
    static void searchByDateRange() {

        LocalDate startDate;
        LocalDate endDate;

        // Read and validate the start date
        while (true) {

            System.out.print("Enter start date (dd-MM-yyyy): ");
            String startText = sc.next();

            try {
                startDate = LocalDate.parse(startText, inputDateFormatter);
                break;

            } catch (DateTimeParseException e) {
                System.out.println(
                    "Invalid date! Please use dd-MM-yyyy format."
                );
            }
        }

        // Read and validate the end date
        while (true) {

            System.out.print("Enter end date (dd-MM-yyyy): ");
            String endText = sc.next();

            try {
                endDate = LocalDate.parse(endText, inputDateFormatter);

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

        System.out.println("\n--- TRANSACTIONS BETWEEN DATES ---");
        System.out.println(
            "From: " + startDate.format(formatter) +
            " To: " + endDate.format(formatter)
        );

        for (String record : transactions) {

            String[] data = record.split("\\|");
            LocalDate transactionDate =
                    LocalDate.parse(data[3], formatter);

            // Include both the start date and end date
            if (!transactionDate.isBefore(startDate) &&
                !transactionDate.isAfter(endDate)) {

                System.out.println(
                    data[0] + " | Rs." + data[1] +
                    " | Category: " + data[2] +
                    " | Date: " + data[3]
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No transactions found within this date range."
            );
        }
    }

}

