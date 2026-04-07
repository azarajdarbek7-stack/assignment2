import java.util.*;

class BankAccount2 {
    String name;
    double balance;

    BankAccount2(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
}

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<BankAccount2> list = new LinkedList<>();

        list.add(new BankAccount2("Ali", 100000));

        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Deposit: ");
        double m = sc.nextDouble();

        for (BankAccount2 a : list) {
            if (a.name.equals(name)) {
                a.balance += m;
                System.out.println("New balance: " + a.balance);
            }
        }
    }
}
