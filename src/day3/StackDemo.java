package day3;
import java.util.*;

public class StackDemo {
public static void main(String[] args) {
	Stack<Integer> s=new Stack<>();
	
	s.push(10);
	s.push(20);
	s.push(30);
	s.push(40);

	
	System.out.println(s);
	
	s.pop();
	System.out.println(s);
	
	System.out.println(s.peek());
	
	System.out.println(s.isEmpty());
	
	System.out.println(s.size());
	
	System.out.println(s.search(10)); //return -1 if elemetn not present
	
	System.out.println(s.contains(10));
	
	//System.out.println(s.clear());     //wont work since clear() return boolean is not applicable for void
	s.clear();
	System.out.println(s);
}
}
