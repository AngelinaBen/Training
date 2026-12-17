package day8;

public class EvenValRec {
	static int sum=0;
	static void EvenNum(int n) {
		if(n<=0) {
			return ;
		}
		EvenNum(n-1);
		if(n%2==0) {
			System.out.println(n+" ");
		}
}
	public static void main(String[] args) {
		System.out.println("Even numbers are:");
		EvenNum(10);
}
}
