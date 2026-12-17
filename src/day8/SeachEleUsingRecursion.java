package day8;

public class SeachEleUsingRecursion {

	
	
	static int count(int[] a, int target, int i) {
		if(i==a.length) return 0;
		int found=0;
		
		if(a[i]==target) { found=i;
		}return found+count(a,i+1,target);
		
	}
	public static void main(String[] args) {
		int[] a= {1,3,4,5,2};
	System.out.println(count(a,0,2));
	}
}
