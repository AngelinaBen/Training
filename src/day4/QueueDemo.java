package day4;
import java.util.*;

public class QueueDemo {
public static void main(String[] args) {
	Queue<String> q=new LinkedList<>();
	q.offer("Apple");
	q.offer("Banana");
	q.offer("Pineapple");
	System.out.println(q);
	
	q.add("Pineapple");
	System.out.println(q);
	
	System.out.println("Peek is: "+q.peek());     //null if empty
	System.out.println(q.element());   //throws nosuchelemetnexception if empty
	
	
    System.out.println("poll(): " + q.poll());        //returns null when empty
    System.out.println("remove(): " + q.remove()); //nosuchelementexception error when empty
    System.out.println(q);
    System.out.println("contains(pineapple): " + q.contains("Pineapple"));
    
    System.out.println(q.isEmpty());
}
}
