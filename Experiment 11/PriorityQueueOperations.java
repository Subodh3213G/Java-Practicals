import java.util.*;

public class PriorityQueueOperations {
    public static void main(String[] args) {
        // Create two priority queues
        PriorityQueue<String> queue1 = new PriorityQueue<>();
        queue1.addAll(Arrays.asList("George", "Jim", "John", "Blake", "Kevin", "Michael"));

        PriorityQueue<String> queue2 = new PriorityQueue<>();
        queue2.addAll(Arrays.asList("George", "Katie", "Kevin", "Michelle", "Ryan"));

        // Display original queues
        System.out.println("Queue1: " + queue1);
        System.out.println("Queue2: " + queue2);

        // --- Union ---
        PriorityQueue<String> union = new PriorityQueue<>(queue1);
        union.addAll(queue2);
        System.out.println("Union: " + union);

        // --- Difference (queue1 - queue2) ---
        PriorityQueue<String> difference = new PriorityQueue<>(queue1);
        difference.removeAll(queue2);
        System.out.println("Difference (queue1 - queue2): " + difference);

        // --- Intersection ---
        PriorityQueue<String> intersection = new PriorityQueue<>(queue1);
        intersection.retainAll(queue2);
        System.out.println("Intersection: " + intersection);
    }
}
