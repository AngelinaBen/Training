package day8;
import java.util.Scanner;

public class OddValRec {
 static int sum=0;
static void OddNum(int n) {
	if(n<=0) {
		return ;
	}
	OddNum(n-1);
	if(n%2!=0) {
	
		System.out.println(n+" ");
	}
} public static void main(String[] args) {
	System.out.println("odd numbers:");
	OddNum(10);
}
	
	
}
