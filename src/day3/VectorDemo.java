package day3;
import java.util.*;

public class VectorDemo {
public static void main(String[] args) {
	Vector<Integer> a=new Vector<>();
	
	a.add(10);
	a.add(20);
	System.out.println(a);
	
	a.add(0,5);
	
	System.out.println(a.get(0));
	
	a.set(0, 2);
	System.out.println(a);
	
	a.remove(0);
	System.out.println(a);
	
	a.addAll(List.of(30,40));
	System.out.println(a);
	
	System.out.println(a.capacity());   //returns 10 which is the internal memory
	
	a.remove(3);     //index mentioned and not the value
	System.out.println(a);
	
	
	
}
}
