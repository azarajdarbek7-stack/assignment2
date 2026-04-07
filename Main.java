import java.util.*;

class BankAccount {
    String name;
    double balance;

    BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance; // исправлено
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static Queue<BankAccount> requests = new LinkedList<>();
    static Queue<String> bills = new LinkedList<>();
    static Stack<String> history = new Stack<>();

    public static void main(String[] args) {

        // добавим тестовые аккаунты, чтобы сразу можно было работать
        accounts.add(new BankAccount("Ali", 150000));
        accounts.add(new BankAccount("Sara", 220000));

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1 - Bank");
            System.out.println("2 - ATM");
            System.out.println("3 - Admin");
            System.out.println("4 - Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            if (choice == 1) bankMenu();
            else if (choice == 2) atmMenu();
            else if (choice == 3) adminMenu();
            else if (choice == 4) break;
            else System.out.println("Wrong choice");
        }

        System.out.println("Exiting program...");
    }

    // ---------------- Bank Menu ----------------
    static void bankMenu() {
        System.out.println("\n--- Bank Menu ---");
        System.out.println("1 - Request account");
        System.out.println("2 - Deposit");
        System.out.println("3 - Withdraw");
        System.out.print("Choose: ");
        int c = sc.nextInt();

        if (c == 1) {
            System.out.print("Enter name: ");
            String name = sc.next();
            requests.add(new BankAccount(name, 0));
            System.out.println("Request added");
        } else if (c == 2) {
            BankAccount acc = findAccount();
            if (acc != null) {
                System.out.print("Deposit amount: ");
                double m = sc.nextDouble();
                acc.balance += m;
                history.push("Deposit " + m + " to " + acc.name);
                System.out.println("New balance: " + acc.balance);
            }
        } else if (c == 3) {
            BankAccount acc = findAccount();
            if (acc != null) {
                System.out.print("Withdraw amount: ");
                double m = sc.nextDouble();
                if (acc.balance >= m) {
                    acc.balance -= m;
                    history.push("Withdraw " + m + " from " + acc.name);
                    System.out.println("New balance: " + acc.balance);
                } else {
                    System.out.println("Not enough money");
                }
            }
        }
    }

    // ---------------- ATM Menu ----------------
    static void atmMenu() {
        System.out.println("\n--- ATM Menu ---");
        System.out.println("1 - Balance enquiry");
        System.out.println("2 - Withdraw");
        System.out.print("Choose: ");
        int c = sc.nextInt();

        BankAccount acc = findAccount();
        if (acc != null) {
            if (c == 1) {
                System.out.println(acc.name + " balance: " + acc.balance);
            } else if (c == 2) {
                System.out.print("Withdraw amount: ");
                double m = sc.nextDouble();
                if (acc.balance >= m) {
                    acc.balance -= m;
                    history.push("Withdraw " + m + " from " + acc.name);
                    System.out.println("New balance: " + acc.balance);
                } else {
                    System.out.println("Not enough money");
                }
            }
        }
    }

    // ---------------- Admin Menu ----------------
    static void adminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1 - Create account");
        System.out.println("2 - Show pending requests");
        System.out.println("3 - Bills");
        System.out.println("4 - Transaction history");
        System.out.print("Choose: ");
        int c = sc.nextInt();

        if (c == 1) {
            if (!requests.isEmpty()) {
                BankAccount acc = requests.poll();
                accounts.add(acc);
                System.out.println("Account created: " + acc.name);
            } else {
                System.out.println("No pending requests");
            }
        } else if (c == 2) {
            if (requests.isEmpty()) {
                System.out.println("No pending requests");
            } else {
                System.out.println("Pending requests:");
                for (BankAccount r : requests) {
                    System.out.println(r.name);
                }
            }
        } else if (c == 3) {
            System.out.println("1 - Add bill");
            System.out.println("2 - Pay next bill");
            System.out.print("Choose: ");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Bill name: ");
                String b = sc.next();
                bills.add(b);
                history.push("Added bill: " + b);
                System.out.println("Bill added: " + b);
            } else if (ch == 2) {
                if (!bills.isEmpty()) {
                    String b = bills.poll();
                    history.push("Paid bill: " + b);
                    System.out.println("Paid bill: " + b);
                } else {
                    System.out.println("No bills to pay");
                }
            }
        } else if (c == 4) {
            if (history.isEmpty()) {
                System.out.println("No transactions yet");
            } else {
                System.out.println("Last transaction: " + history.peek());
                System.out.print("Undo last transaction? (y/n): ");
                String ans = sc.next();
                if (ans.equalsIgnoreCase("y")) {
                    String undone = history.pop();
                    System.out.println("Undone: " + undone);
                }
            }
        }
    }

    // ---------------- Find Account ----------------
    static BankAccount findAccount() {
        System.out.print("Enter name: ");
        String name = sc.next();
        for (BankAccount a : accounts) {
            if (a.name.equalsIgnoreCase(name)) {
                return a;
            }
        }
        System.out.println("Account not found");
        return null;
    }
}