
# SpendWise – Personal Expense Tracker

SpendWise is a Java-based console application that helps users manage their income, expenses, and monthly budgets.

## Features

- Add income
- Add expenses
- Select transaction categories
- Automatically record transaction dates
- View transaction history
- Calculate remaining balance
- Save transactions permanently using file handling
- View monthly income and expense summaries
- Analyze expenses category-wise
- Identify the highest spending category
- Set and update monthly budgets
- View monthly budget status
- Receive a warning when expenses exceed the budget

## Technologies Used

- Java
- ArrayList
- File Handling
- LocalDate
- DateTimeFormatter
- Git
- GitHub
- VS Code

## Project Structure

```text
SpendWise/
│
├── Main.java
├── README.md
├── .gitignore
├── transactions.txt
└── budget.txt
```

Note: `transactions.txt` and `budget.txt` are generated locally when the application is used. They are excluded from GitHub because they contain personal financial data.

## How to Run

1. Install Java JDK.
2. Clone or download this repository.
3. Open the project folder in VS Code.
4. Open the terminal.
5. Compile the program:

```bash
javac Main.java
```

6. Run the application:

```bash
java Main
```

## Application Menu

1. Add Income
2. Add Expense
3. View Transactions
4. View Balance
5. Monthly Expense Summary
6. Category-wise Expense Analysis
7. Exit
8. Set Monthly Budget
9. View Budget Status

## Data Storage

SpendWise uses text files to store data permanently:

- `transactions.txt` stores income and expense records.
- `budget.txt` stores monthly budget details.

These files are created locally and are not uploaded to GitHub.

## Version History

- Version 1.0 – Basic income and expense tracking
- Version 2.0 – Transaction history and balance calculation
- Version 3.0 – Permanent storage using file handling
- Version 4.0 – Monthly expense summary
- Version 5.0 – Category-wise expense analysis
- Version 6.0 – Monthly budget management

## Developer

Renugadevi S

B.Tech Artificial Intelligence and Data Science
