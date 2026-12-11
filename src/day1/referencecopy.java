package day1;
import java.util.Arrays;
import java.util.Scanner;

public class referencecopy {
public static void main(String[] args) {
	int[] a= {10,20,30};
	int[] b=a;
	a[0]=100;
	System.out.println(Arrays.toString(a));
	System.out.println(Arrays.toString(b));
}
}
