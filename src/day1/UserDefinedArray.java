package day1;
import java.util.Arrays;
import java.util.Scanner;

public class UserDefinedArray {
	  
	    public static void printArray(int[] arr) {
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	        System.out.println();
	    }
	
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the total no of elements: ");
	int n=sc.nextInt();
	
	int[] arr=new int[n];
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
	}
printArray(arr);
}
}


