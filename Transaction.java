
public class Transaction {

    String type;
    double amount;
    String category;
    String date;

    public Transaction(String type, double amount, String category, String date) {

        this.type = type;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String toFileString() {

        return type + "|" + amount + "|" + category + "|" + date;
    }

    public void displayTransaction(int number) {

        System.out.println(
            number + ". " + type +
            " | Rs." + amount +
            " | Category: " + category +
            " | Date: " + date
        );
    }
}
