package day8;
import java.util.*;

public class BinaryStringCombination {
static List<String> build(int n){
	List<String> ans=new ArrayList<>();
	ans.add("");
	System.out.println("before entering the loop");
	System.out.println("Ans="+ans);
	for(int i=0;i<n;i++) {
		List<String> next=new ArrayList<>();
		
		for(String s:ans) 
			for(char c: "01".toCharArray()) 
				next.add(s+c);
			ans=next;
			System.out.println((i+1)+" iteration :");
			System.out.println("ans="+ans);
			}
	return ans;
		}
public static void main(String[] args) {
	build(2);
}
	
}
