package day8;

public class Fibonacci {
/*  public static void main(String[] args) {
	int first=0;
	int sec=1;
	for(int i=0;i<10;i++) {
		System.out.println(first+" ");
		int temp=first+sec;
		first=sec;
		sec=temp;
	}
	}
	*/
	
	public static int fib(int n) {
		if(n<=1) {
			return n;
			
		}
		return fib(n-1)+fib(n-2);
	}
	public static void main(String[] args) {
		int n=10;
		for(int i=0;i<n;i++) {
			System.out.println(fib(i)+" ");
		}
	}
}

