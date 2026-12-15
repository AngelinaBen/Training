package day4;
import java.util.*;

public class FirstLastOccurence {
public static void main(String[] args) {
	int target=2;
	
	ArrayList<Integer> h=new ArrayList<>();
	
	h.addAll(Arrays.asList(1,2,2,2,2,3,5));
	System.out.println(h.indexOf(target));
	System.out.println(h.lastIndexOf(target));
}
}
