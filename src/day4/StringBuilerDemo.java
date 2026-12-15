package day4;
import java.util.*;

public class StringBuilerDemo {
public static void main(String[] args) {
	StringBuilder s1=new StringBuilder("Java");
	
	
	StringBuilder s2=s1;
	s1=s1.append("Labs");   //no concat in stringbuilders
	
	System.out.println(s1);
	System.out.println(s2);
	
	System.out.println(s1.append("Angelina"));
	
	System.out.println(s1.insert(4, " "));
	
	System.out.println(s2.reverse());
	
	System.out.println(s1.capacity());
	System.out.println(s1.length());
	

	
}
}
