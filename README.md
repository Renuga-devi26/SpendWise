# SpendWise – Personal Expense Tracker

SpendWise is a Java-based console application designed to help users manage their personal income, expenses, and monthly budgets.

The application allows users to record financial transactions, monitor spending patterns, analyze expenses, search transactions, and track monthly budget limits.

## Features

### 1. Income Management
- Add income records.
- Select income categories.
- Automatically record transaction dates.

### 2. Expense Management
- Add expense records.
- Select expense categories such as Food, Travel, Shopping, Bills, and Other.
- Automatically record transaction dates.

### 3. Transaction History
- View all recorded income and expenses.
- Display transaction amount, category, type, and date.

### 4. Balance Management
- Calculate total income.
- Calculate total expenses.
- Display the remaining balance.

### 5. Monthly Expense Summary
- View monthly income.
- View monthly expenses.
- Calculate the remaining balance for a selected month and year.

### 6. Category-wise Expense Analysis
- Analyze expenses by category.
- Calculate total spending in each category.
- Identify the highest spending category.
- Calculate each category's percentage of total expenses.

### 7. Monthly Budget Management
- Set a monthly budget.
- Update an existing monthly budget.
- View the total expenses for a selected month.
- Calculate the remaining budget.
- Display a warning when expenses exceed the budget.

### 8. Transaction Search and Filtering
- Search transactions by category.
- Filter transactions by type (Income or Expense).
- Filter transactions by month and year.

### 9. Input Validation and Error Handling
- Reject zero and negative income amounts.
- Reject zero and negative expense amounts.
- Handle invalid text entered instead of numeric values.
- Validate menu choices.
- Validate month and year inputs.
- Prevent invalid monthly budget amounts.
- Display clear error messages for invalid inputs.

## Technologies Used

- Java
- ArrayList
- File Handling
- FileWriter
- FileReader
- BufferedReader
- LocalDate
- DateTimeFormatter
- Git and GitHub
- Visual Studio Code

## Project Structure

```text
SpendWise/
├── Main.java
├── ArrayListDemo.java
├── README.md
└── .gitignore
```

## Local Data Files

The application automatically creates and uses the following files:

- `transactions.txt` – Stores income and expense transactions.
- `budget.txt` – Stores monthly budget information.

These files are generated locally and excluded from GitHub to protect personal financial data.

## How to Run the Project

### Prerequisites

- Java Development Kit (JDK)
- Visual Studio Code or another Java IDE
- Git (optional, for cloning the repository)

### Step 1: Clone the Repository

```bash
git clone https://github.com/Renuga-devi26/SpendWise.git
```

### Step 2: Open the Project Folder

```bash
cd SpendWise
```

### Step 3: Compile the Java Program

```bash
javac Main.java
```

### Step 4: Run the Application

```bash
java Main
```

## Application Menu

```text
========== SPENDWISE ==========
     Personal Expense Tracker
================================

1. Add Income
2. Add Expense
3. View Transactions
4. View Balance
5. Monthly Expense Summary
6. Category-wise Expense Analysis
7. Exit
8. Set Monthly Budget
9. View Budget Status
10. Search Transactions by Category
11. Filter Transactions by Type
12. Filter Transactions by Month
```

## Data Storage

SpendWise uses Java file handling to save financial information permanently.

### Transaction Storage

Transactions are stored in `transactions.txt`.

Example:

```text
Income|20000.0|Salary|05-12-2026
Expense|5000.0|Food|05-12-2026
```

### Budget Storage

Monthly budgets are stored in `budget.txt`.

Example:

```text
12|2026|15000.0
```

The application loads previously saved records when it starts.

## Version History

| Version | Features |
|---|---|
| Version 1.0 | Basic income and expense tracking |
| Version 2.0 | Transaction history and balance calculation |
| Version 3.0 | Permanent data storage using file handling |
| Version 4.0 | Monthly expense summary |
| Version 5.0 | Category-wise expense analysis |
| Version 6.0 | Monthly budget management |
| Version 7.0 | Search and filter transactions |
| Version 8.0 | Input validation and error handling |

## Future Enhancements

- Date-wise expense reports.
- Graphical representation of expenses.
- Improved user interface.
- Database integration.

## Developer

**Renugadevi S**

B.Tech – Artificial Intelligence and Data Science

Sri Krishna College of Engineering and Technology

GitHub: https://github.com/Renuga-devi26

---

**Project:** SpendWise – Personal Expense Tracker

**Current Version:** 8.0