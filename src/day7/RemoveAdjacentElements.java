package day7;
import java.util.Stack;

public class RemoveAdjacentElements {
static String removeDuplicates(String text) {
	Stack<Character> s=new Stack<>();
	for(char c:text.toCharArray()) {
		if(!s.isEmpty() && s.peek() ==c) s.pop();
		else s.push(c);
		System.out.println("s="+s);
		System.out.println("c="+c);
		
	}StringBuilder ans=new StringBuilder();
	for(char c:s) { ans.append(c); }
	return ans.toString();
} public static void main(String[] args) {
	System.out.println(removeDuplicates("maamm"));
}
}
