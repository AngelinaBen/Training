package day4;
import java.util.*;

public class RemoveDuplicates {
public static void main(String[] args) {
	ArrayList<Integer> h=new ArrayList<>(Arrays.asList(1,2,2,3,4,4,5));
	ArrayList<Integer> res=new ArrayList<>();
	
	for(int num:h) {
		if(!res.contains(num)) {
			res.add(num);
		}
	}
	System.out.println(res);
	
	
	
}
}
