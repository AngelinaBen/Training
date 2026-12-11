package day3;
import java.util.*;

public class HashSetDemo {
public static void main(String[] args) {
	HashSet<Integer> b=new HashSet<>();
	
	b.add(10);
	b.add(20);
	b.add(30);
	HashSet<Integer> a=new HashSet<>();
	a.add(40);
	a.add(50);
	b.addAll(a);
	System.out.println(b);
	
	
}

}
