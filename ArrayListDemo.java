
import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList<String> transactions = new ArrayList<>();

        transactions.add("Food - 200");
        transactions.add("Travel - 100");
        transactions.add("Shopping - 500");

        System.out.println("My Transactions:");

        System.out.println(transactions.get(0));
        System.out.println(transactions.get(1));
        System.out.println(transactions.get(2));

        System.out.println("Total Transactions: " + transactions.size());
    }
}
