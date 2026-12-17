package day8;

public class MultiplicateRecursion {
static void multiplicate(int n,int i) {
	if(i>10) {
		return;
	}
		
	System.out.println(n+"x"+i+"="+(n*i));
	multiplicate(n,i+1);
}
public static void main(String[] args) {
	int num=5;
	System.out.println("Multiplication table of" + num+"is: ");
	multiplicate(num,1);
}
}
