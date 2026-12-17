package day8;

public class Rec {
	static void print(int[] a,int i) {
		if(i<0) return ;
		System.out.println(a[i]+ "");
			print(a,i-1);
			
}
public static void main(String[] args) {
	int[] a= {4,3,5,3,2,5};
	print (a,a.length-1);
	
}
}
