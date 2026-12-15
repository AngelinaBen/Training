package day6;
import java.util.Scanner;
import java.util.*;

public class ReverseLinkedList {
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
	public void reverse() {
		Node curr=head;
		Node prev=null;
		
		tail=head;
		
		while(curr!=null) {
			Node next=curr.next;
			curr.next=prev;
			prev=curr;
			curr=next;
		}
		head=prev;
	}
	
	public void display() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.val+"->");
			temp=temp.next;
		}
		System.out.println("null");
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ReverseLinkedList list=new ReverseLinkedList();
		System.out.println("Enter no of ele:");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			list.insert(sc.nextInt());
		}
		list.reverse();
		list.display();
    }
}