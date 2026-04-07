import java.util.*;

class BankAccount5 {
    String name;

    BankAccount5(String name) {
        this.name = name;
    }
}

public class Task5 {
    public static void main(String[] args) {
        Queue<BankAccount5> requests = new LinkedList<>();
        LinkedList<BankAccount5> accounts = new LinkedList<>();

        requests.add(new BankAccount5("Ali"));
        requests.add(new BankAccount5("Sara"));

        BankAccount5 acc = requests.poll();
        accounts.add(acc);

        System.out.println("Created: " + acc.name);

        System.out.println("Pending:");
        for (BankAccount5 r : requests) {
            System.out.println(r.name);
        }
    }
}
