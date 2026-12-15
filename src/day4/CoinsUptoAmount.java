package day4;
import java.util.Scanner;

public class CoinsUptoAmount {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the amount of each: ");
	int a500=sc.nextInt();
	int a200=sc.nextInt();
	int a100=sc.nextInt();
	int a50=sc.nextInt();
	int a20=sc.nextInt();
	int a10=sc.nextInt();
	int a5=sc.nextInt();
	int a2=sc.nextInt();
	int a1=sc.nextInt();
	
	int res=500*a500+200*a200+100*a100+50*a50+20*a20+10*a10+5*a5+2*a2+1*a1;
	System.out.println("Total amount is: "+res);
	

	/*System.out.println("500 notes: "+n/500); n=n%500;
	System.out.println("200 notes: "+n/200); n=n%200;
	System.out.println("100 notes: "+n/100); n=n%100;
	System.out.println("50 notes: "+n/50); n=n%50;
	System.out.println("20 notes: "+n/20); n=n%20;
	System.out.println("10 notes: "+n/10); n=n%10;
	System.out.println("5 notes: "+n/5); n=n%5;
	System.out.println("2 notes: "+n/2); n=n%2;
	System.out.println("1 notes: "+n/10); n=n%1;
		*/
}
}
