package day3;
import java.util.*;

public class LinkedListDemo {
public static void main(String[] args) {
	LinkedList<Integer>a=new LinkedList<>();
	a.add(10);
	a.add(20);
	System.out.println(a);
	System.out.println(a.add(30));    //return true or false
	
	a.add(1,40);
	System.out.println(a);
	
	System.out.println(a.get(3));
	
	a.set(2,15);
	System.out.println(a);
	
	System.out.println(a.lastIndexOf(15));
	a.addAll(List.of(50,60));
	System.out.println(a);
	
	
}
}
