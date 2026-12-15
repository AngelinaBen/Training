package day4;
import java.util.*;

public class ArrayDequeDemo {
	 public static void main(String[] args) {
	        Deque<Integer> dq = new ArrayDeque<>();

	        dq.addFirst(10);
	        dq.addLast(20);
	        dq.offerFirst(5);
	        dq.offerLast(25);
	        dq.add(30);
	        dq.offer(35);
	        dq.push(1);
	        System.out.println("Deque: " + dq);

	        System.out.println("getFirst(): " + dq.getFirst());
	        System.out.println("getLast(): " + dq.getLast());
	        System.out.println("peekFirst(): " + dq.peekFirst());
	        System.out.println("peekLast(): " + dq.peekLast());
	        System.out.println("peek(): " + dq.peek());
	        System.out.println("element(): " + dq.element());

	        System.out.println("pop(): " + dq.pop());
	        System.out.println("removeFirst(): " + dq.removeFirst());
	        System.out.println("removeLast(): " + dq.removeLast());
	        System.out.println("pollFirst(): " + dq.pollFirst());
	        System.out.println("pollLast(): " + dq.pollLast());
	        System.out.println("poll(): " + dq.poll());
	        System.out.println("remove(): " + dq.remove());

	        dq.offer(100);
	        dq.offer(200);
	        System.out.println("contains(100): " + dq.contains(100));
	        System.out.println("size(): " + dq.size());
	        System.out.println("isEmpty(): " + dq.isEmpty());

	        dq.clear();
	        System.out.println("isEmpty() after clear: " + dq.isEmpty());
	        System.out.println("poll() on empty: " + dq.poll());
	    }
}
