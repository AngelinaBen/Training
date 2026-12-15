package day6;
import java.util.LinkedList;
import java.util.Scanner;


//Sum of Node elements
public class LinkedListDemo {
	
	static class Node{
		int val;
		Node next;
		
		Node(int val){
			this.val=val;
			this.next=null;
		}
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	Node head=null;
	Node tail=null;	
	System.out.println("Enter the no of elements: ");
	int n=sc.nextInt();
	
	for(int i=0;i<n;i++) {
		int num=sc.nextInt();
		Node newNode=new Node(num);
		
		if(head==null) {
			head=newNode;
			tail=newNode;
		}else {
			tail.next=newNode;
			tail=newNode;
		}
	}
	
	int sum=0;
	Node current=head;
	while(current!=null) {
		sum+=current.val;
		current=current.next;
		
	}
	System.out.println("Sum is: "+sum);
}
}
