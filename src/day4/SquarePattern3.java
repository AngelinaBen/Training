package day4;
import java.util.*;
import java.util.Scanner;

public class SquarePattern3 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String s=sc.next();
	char[] ch=s.toCharArray();
	
	for(int i=0;i<ch.length;i++) {
		for(int j=0;j<ch.length;j++) {
			System.out.print(ch[j]+" ");
		}
		System.out.println();
	}
}
}
