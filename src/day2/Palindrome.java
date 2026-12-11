package day2;
import java.util.Scanner;

public class Palindrome {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the word to check: ");
	String s=sc.next();
	int left=0; int right=s.length()-1;
	
	while(left<right) {
	
	if(s.charAt(left)==s.charAt(right)) {
		System.out.println("Word is a palindrome!");
	}else {
		System.out.println("Not a palindrome!");
	}break;
	}
}
}
