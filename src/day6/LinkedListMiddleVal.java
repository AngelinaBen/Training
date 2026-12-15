package day6;
import java.util.Scanner;

public class LinkedListMiddleVal {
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
	public void display() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.val+"->");
			temp=temp.next;
		}
		System.out.println("null");
	}
	public void findMiddle() {
		Node slow=head;
		Node fast=head;
		
		while(fast!=null && fast.next!=null) {
			slow=slow.next;
			fast=fast.next.next;
			System.out.println("slow pointer value: "+slow.val);
			System.out.println("Fast pointer value: "+fast.val);
		}
		System.out.println("Middle elmt is: "+slow.val);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		LinkedListMiddleVal list=new LinkedListMiddleVal();
		System.out.println("Enter no of ele:");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			list.insert(sc.nextInt());
		}
		list.findMiddle();
		list.display();
    }
}
