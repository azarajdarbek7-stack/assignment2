import java.util.*;

class BankAccount1 {
    String name;
    double balance;

    BankAccount1(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
}

public class Task1 {
    public static void main(String[] args) {
        LinkedList<BankAccount1> list = new LinkedList<>();

        list.add(new BankAccount1("Ali", 150000));
        list.add(new BankAccount1("Sara", 220000));

        System.out.println("Accounts:");
        for (BankAccount1 a : list) {
            System.out.println(a.name + " - " + a.balance);
        }
    }
}
