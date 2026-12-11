package day3;
import java.util.*;

public class ArrayListDemo{
public static void main(String[] args) {
	ArrayList<Integer>a=new ArrayList<>();
	a.add(10);
	a.add(20);
	a.add(0,5);   //(index,value)
	

	System.out.println(a.add(30));
	System.out.println(a);
	System.out.println(a.get(0));
	a.set(1, 200);
	System.out.println(a);
	
	System.out.println(a.remove(1));
	System.out.println(a);
	
	a.remove(Integer.valueOf(30));
	System.out.println(a);
	
	
	System.out.println(a.contains(5));
	
	System.out.println(a.indexOf(20));
	
	System.out.println(a.lastIndexOf(a));
	
	System.out.println(a.size());
	
	//System.out.println(a.clear());  wont work cos clear() has void type
	
	/*a.clear();
	System.out.println(a);  */   //works
	
	/* int [] b= {30,40};
	a.addAll(b);
	System.out.println(a); */ //wont work cos addAll requires another arraylist
	
	a.addAll(List.of(30,40));
	System.out.println(a);
	
	a.removeAll(List.of(30,40));
	System.out.println(a);
	
	a.addAll(List.of(30,40));
	a.retainAll(List.of(5,20));

	
	

	
}
}