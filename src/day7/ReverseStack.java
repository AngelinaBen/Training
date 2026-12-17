package day7;
import java.util.Stack; 

public class ReverseStack {

	static String reverse(String text) {
		Stack<Character> s = new Stack<>();
		for (char c : text.toCharArray()) {
			s.push(c);
		}

		StringBuilder ans = new StringBuilder();
		while (!s.isEmpty()) { 
			ans.append(s.pop());
		}

		return ans.toString(); 
	}

	public static void main(String[] args) {
		String input = "Hello";
		System.out.println("Original: " + input);
		System.out.println("Reversed: " + reverse(input)); 
	}
}
