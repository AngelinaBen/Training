package day1;
import java.util.Arrays;

public class shallowcopy {
public static void main(String[] args) {
	int[][] a= {{10,20},{30,40}};
	int [][] b=a.clone();
	a[0][0]=100;
	System.out.println(Arrays.toString(a));
	System.out.println(Arrays.toString(b));
	
}
}
