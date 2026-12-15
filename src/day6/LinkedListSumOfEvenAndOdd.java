package day6;
import java.util.Scanner;

public class LinkedListSumOfEvenAndOdd {

	
	static class Node{
		int val;
		Node next;
		
		Node(int val){
			this.val=val;
			this.next=null;
		}
	}
	Node head=null;
	Node tail=null;
	
	//insertion 
	public void insert(int val) {
		Node newNode=new Node(val);
		if(head==null) {
			head=newNode;
			tail=newNode;
		}else {
			tail.next=newNode;
			tail=newNode;
		}
	}
	public void calc() {
		int EvenSum=0; int OddSum=0;
		
		Node curr=head;
		while(curr!=null) {
			if(curr.val%2==0) {
				EvenSum+=curr.val;
			}else {
				OddSum+=curr.val;
			}curr=curr.next;
		}
		System.out.println("Evensum is: "+EvenSum);
		System.out.println("Odd sum is: "+OddSum);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		LinkedListSumOfEvenAndOdd list=new LinkedListSumOfEvenAndOdd();
		System.out.println("Enter no of ele:");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			list.insert(sc.nextInt());
		}
		list.calc();
		
		
	}
}
