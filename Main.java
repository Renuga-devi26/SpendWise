
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> transactions = new ArrayList<>();

        double totalIncome = 0;
        double totalExpenses = 0;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // LOAD OLD TRANSACTIONS
        try {
            BufferedReader reader =
                    new BufferedReader(new FileReader("transactions.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] details = line.split("\\|", 4);

                if (details.length == 4) {

                    String type = details[0].trim();
                    double amount = Double.parseDouble(details[1]);

                    transactions.add(
                            type + " | Rs." + amount +
                            " | Category: " + details[2] +
                            " | Date: " + details[3]
                    );

                    if (type.equals("Income")) {
                        totalIncome += amount;
                    } else if (type.equals("Expense")) {
                        totalExpenses += amount;
                    }
                }
            }

            reader.close();

            System.out.println("Previous transactions loaded!");

        } catch (IOException e) {
            System.out.println("Starting new SpendWise account.");
        }

        boolean running = true;

        while (running) {

            System.out.println("\n===== SPENDWISE =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Balance");
            System.out.println("5. Monthly Expense Summary");
            System.out.println("6. Category-wise Expense Analysis");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter income amount: ");
                    double income = sc.nextDouble();

                    if (income > 0) {

                        System.out.println("\n--- INCOME CATEGORY ---");
                        System.out.println("1. Salary");
                        System.out.println("2. Scholarship");
                        System.out.println("3. Other");

                        System.out.print("Choose category: ");
                        int incomeChoice = sc.nextInt();

                        String category;

                        switch (incomeChoice) {
                            case 1:
                                category = "Salary";
                                break;
                            case 2:
                                category = "Scholarship";
                                break;
                            default:
                                category = "Other";
                        }

                        String date =
                                LocalDate.now().format(formatter);

                        String record = "Income|" + income +
                                "|" + category + "|" + date;

                        try {
                            FileWriter writer =
                                    new FileWriter("transactions.txt", true);

                            writer.write(record);
                            writer.write(System.lineSeparator());
                            writer.close();

                            totalIncome += income;

                            transactions.add(
                                    "Income | Rs." + income +
                                    " | Category: " + category +
                                    " | Date: " + date
                            );

                            System.out.println("Income added successfully!");
                            System.out.println("Transaction saved!");

                        } catch (IOException e) {
                            System.out.println("Error saving transaction!");
                        }

                    } else {
                        System.out.println("Invalid amount!");
                    }
                    break;

                case 2:

                    System.out.print("Enter expense amount: ");
                    double expense = sc.nextDouble();

                    if (expense > 0) {

                        System.out.println("\n--- EXPENSE CATEGORY ---");
                        System.out.println("1. Food");
                        System.out.println("2. Travel");
                        System.out.println("3. Shopping");
                        System.out.println("4. Bills");
                        System.out.println("5. Other");

                        System.out.print("Choose category: ");
                        int expenseChoice = sc.nextInt();

                        String category;

                        switch (expenseChoice) {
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
                            default:
                                category = "Other";
                        }

                        String date =
                                LocalDate.now().format(formatter);

                        String record = "Expense|" + expense +
                                "|" + category + "|" + date;

                        try {
                            FileWriter writer =
                                    new FileWriter("transactions.txt", true);

                            writer.write(record);
                            writer.write(System.lineSeparator());
                            writer.close();

                            totalExpenses += expense;

                            transactions.add(
                                    "Expense | Rs." + expense +
                                    " | Category: " + category +
                                    " | Date: " + date
                            );

                            System.out.println("Expense added successfully!");
                            System.out.println("Transaction saved!");

                        } catch (IOException e) {
                            System.out.println("Error saving transaction!");
                        }

                    } else {
                        System.out.println("Invalid amount!");
                    }
                    break;

                case 3:

                    System.out.println("\n--- TRANSACTION HISTORY ---");

                    if (transactions.isEmpty()) {
                        System.out.println("No transactions found.");
                    } else {
                        for (int i = 0; i < transactions.size(); i++) {
                            System.out.println(
                                    (i + 1) + ". " + transactions.get(i)
                            );
                        }
                    }
                    break;

                case 4:

                    double balance = totalIncome - totalExpenses;

                    System.out.println("\n--- ACCOUNT SUMMARY ---");
                    System.out.println("Total Income: Rs." + totalIncome);
                    System.out.println("Total Expenses: Rs." + totalExpenses);
                    System.out.println("Remaining Balance: Rs." + balance);
                    break;

                case 5:

                    System.out.print("Enter month (1-12): ");
                    int month = sc.nextInt();

                    System.out.print("Enter year (example: 2026): ");
                    int year = sc.nextInt();

                    if (month < 1 || month > 12 || year < 1) {
                        System.out.println("Invalid month or year!");
                        break;
                    }

                    double monthlyIncome = 0;
                    double monthlyExpenses = 0;

                    for (int i = 0; i < transactions.size(); i++) {

                        String line = transactions.get(i);

                        String[] details = line.split("\\|", 4);

                        String type = details[0].trim();

                        double amount = Double.parseDouble(
                                details[1].replace("Rs.", "").trim()
                        );

                        String date =
                                details[3].replace("Date:", "").trim();

                        LocalDate transactionDate =
                                LocalDate.parse(date, formatter);

                        if (transactionDate.getMonthValue() == month &&
                            transactionDate.getYear() == year) {

                            if (type.equals("Income")) {
                                monthlyIncome += amount;
                            } else if (type.equals("Expense")) {
                                monthlyExpenses += amount;
                            }
                        }
                    }

                    System.out.println("\n--- MONTHLY SUMMARY ---");
                    System.out.println("Month: " + month + "/" + year);
                    System.out.println("Monthly Income: Rs." + monthlyIncome);
                    System.out.println("Monthly Expenses: Rs." + monthlyExpenses);
                    System.out.println("Remaining Balance: Rs." +
                            (monthlyIncome - monthlyExpenses));

                    break;

                case 6:

                    System.out.print("Enter month (1-12): ");
                    int analysisMonth = sc.nextInt();

                    System.out.print("Enter year: ");
                    int analysisYear = sc.nextInt();

                    if (analysisMonth < 1 || analysisMonth > 12 ||
                        analysisYear < 1) {
                        System.out.println("Invalid month or year!");
                        break;
                    }

                    double food = 0;
                    double travel = 0;
                    double shopping = 0;
                    double bills = 0;
                    double other = 0;

                    double categoryTotal = 0;

                    for (int i = 0; i < transactions.size(); i++) {

                        String line = transactions.get(i);

                        String[] details = line.split("\\|", 4);

                        String type = details[0].trim();

                        if (type.equals("Expense")) {

                            double amount = Double.parseDouble(
                                    details[1].replace("Rs.", "").trim()
                            );

                            String category =
                                    details[2].replace("Category:", "").trim();

                            String date =
                                    details[3].replace("Date:", "").trim();

                            LocalDate transactionDate =
                                    LocalDate.parse(date, formatter);

                            if (transactionDate.getMonthValue() == analysisMonth &&
                                transactionDate.getYear() == analysisYear) {

                                categoryTotal += amount;

                                switch (category) {
                                    case "Food":
                                        food += amount;
                                        break;

                                    case "Travel":
                                        travel += amount;
                                        break;

                                    case "Shopping":
                                        shopping += amount;
                                        break;

                                    case "Bills":
                                        bills += amount;
                                        break;

                                    default:
                                        other += amount;
                                }
                            }
                        }
                    }

                    System.out.println("\n--- CATEGORY-WISE EXPENSE ANALYSIS ---");
                    System.out.println("Month: " +
                            analysisMonth + "/" + analysisYear);

                    System.out.println("Food: Rs." + food);
                    System.out.println("Travel: Rs." + travel);
                    System.out.println("Shopping: Rs." + shopping);
                    System.out.println("Bills: Rs." + bills);
                    System.out.println("Other: Rs." + other);

                    System.out.println("------------------------------");
                    System.out.println("Total Expenses: Rs." + categoryTotal);

                    if (categoryTotal > 0) {

                        double highest = food;
                        String highestCategory = "Food";

                        if (travel > highest) {
                            highest = travel;
                            highestCategory = "Travel";
                        }

                        if (shopping > highest) {
                            highest = shopping;
                            highestCategory = "Shopping";
                        }

                        if (bills > highest) {
                            highest = bills;
                            highestCategory = "Bills";
                        }

                        if (other > highest) {
                            highest = other;
                            highestCategory = "Other";
                        }

                        System.out.println("Highest Spending Category: " +
                                highestCategory);

                        double percentage =
                                (highest / categoryTotal) * 100;

                        System.out.println("Percentage of Total Expenses: " +
                                String.format("%.2f", percentage) + "%");

                    } else {
                        System.out.println("No expenses found for this month.");
                    }

                    break;

                case 7:

                    System.out.println("Thank you for using SpendWise!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
