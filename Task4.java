import java.util.*;

public class Task4 {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        queue.add("Electricity");
        queue.add("Internet");

        System.out.println("Processing: " + queue.poll());
        System.out.println("Remaining: " + queue);
    }
}