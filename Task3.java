import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        stack.push("Deposit 50000");
        stack.push("Withdraw 20000");

        System.out.println("Last: " + stack.peek());

        stack.pop();
        System.out.println("After undo: " + stack.peek());
    }
}
