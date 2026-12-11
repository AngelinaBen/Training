package day1;
import java.util.Scanner;
import java.util.Arrays;
public class average {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the no of elements: ");
	int n=sc.nextInt();
	
	int[] arr=new int[n];
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.nextInt();
	}
	int sum=0; int avg=0;
	
	for(int i=0;i<n;i++) {
		sum+=arr[i];
	}
	avg=sum/n;
	System.out.println("Average is: "+avg);
}
}
