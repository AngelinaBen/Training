package day1;
import java.util.Arrays;


public class Main {
public static void main(String[] args) {
	
	int[] num= {10,20,30,40,50,11};
	int largest=num[0];
	int smallest=num[0];
	int ecount=0;
	int ocount=0;
	for(int no:num) {
	if(no>largest) {
		largest=no;
	}if(smallest>no) {
		smallest=no;
	}
	if(no%2==0) {
		ecount+=1;
	}else {
		ocount+=1;
	}
}System.out.println("Largest is: "+largest);
System.out.println("Smallest is: "+smallest);
System.out.println("Even count is: "+ecount);
System.out.println("Odd count is: "+ocount);


}
}

