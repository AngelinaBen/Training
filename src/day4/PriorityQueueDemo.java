package day4;
import java.util.*;

public class PriorityQueueDemo {
	public static void main(String[] args) {
        
        Queue<Integer> pq = new PriorityQueue<>();

        
        pq.add(30);
        pq.offer(10); // Smallest element moves to the head
        pq.offer(20);
        
        System.out.println("Internal heap view: " + pq);

  
        System.out.println("peek(): " + pq.peek());       // Returns 10 (null if empty)
        System.out.println("element(): " + pq.element()); // Returns 10 (throws NoSuchElementException if empty)

        System.out.println("poll(): " + pq.poll());       // Removes and returns 10
        System.out.println("remove(): " + pq.remove());   // Removes and returns 20 (next smallest)
        System.out.println("Remaining elements: " + pq);  // [30]

       
        System.out.println("contains(30): " + pq.contains(30)); // true
        System.out.println("size(): " + pq.size());             // 1
        System.out.println("isEmpty(): " + pq.isEmpty());       // false

        pq.clear();
        System.out.println("isEmpty() after clear(): " + pq.isEmpty()); // true
        System.out.println("poll() on empty queue: " + pq.poll());     // Returns null safely
    }
}
