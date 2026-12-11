package day2;
import java.util.Arrays;

public class BuiltInFunctions {
public static void main(String[] args) {
	//int[] arr= {10,50,60,40};
	/* Arrays.sort(arr);
	System.out.println(Arrays.toString(arr)); */
	
	/*Arrays.sort(arr,1,4);
	System.out.println(Arrays.toString(arr));*/
	
	//int[] arr=new int[10];
	//Arrays.fill(arr, 7);
	
	//Arrays.fill(arr,1,4,7);    //fill range
	
	//Arrays.setAll(arr, i->(i+1)*10);    //shorthand function
	//int index=Arrays.binarySearch(arr, 60);
	
	//int[][] a= {{10,20,50},{30,34,59}};
	//int[] b=Arrays.copyOf(a,4);    (original length, new length);
	//int[] b=Arrays.copyOfRange(a,1,4);
	
	//int[][] b= {{10,30,30},{67,30,70}};
	
	//System.arraycopy(a, 1, b, 0, 2);   /* (source array, start from source array, dest array, start index in b, no of elemetns to be copied*/)
	
	//System.out.println(Arrays.compare(a, b)); //gives 0 when equal, if array a greater then positive, else negative
	//System.out.println(Arrays.equals(a, b)); //checks if both arrays have same element, returns true/false
	//System.out.println(Arrays.toString(b));
	
	//System.out.println(Arrays.mismatch(a,b)); //-1 when equal, returns the index of first mismatch
	
	//System.out.println(Arrays.deepToString(a)); //2d array to readable string
	//System.out.println(Arrays.deepEquals(a, b)); //true for if two 2d arrays are equal

	
	
	//int sum=Arrays.stream(a).sum();      //return sum
	//int min=Arrays.stream(a).min().orElse(0);   //similar syntax for max,avg
	//System.out.println(min);

	//int[] a= {10,20,30,11};
	//int[] even=Arrays.stream(a).filter(x->x%2==0).toArray();
	
	//long even=Arrays.stream(a).filter(x->x%2==0).count();
	//System.out.println(even);
	
	int [] a= {8,3,5,3,9,3,3};
	/* int count=0;
	for(int i=0;i<a.length;i++) {
		if(a[i]==3) {
			count+=1;
		}
	}System.out.println(count); */
	
	
}
}
