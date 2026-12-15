package day6;
import java.util.Scanner;
public class MergeTwoSorted {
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
		
		public static MergeTwoSorted merge(MergeTwoSorted list1, MergeTwoSorted list2) {
			Node p1=list1.head;
			Node p2=list2.head;
			
			Node dummy=new Node(-1);
			Node curr=dummy;
			
			while(p1!=null && p2!=null) {
				if(p1.val<=p2.val) {
					curr.next=p1;
					p1=p1.next;
				}else {
					curr.next=p2;
					p2=p2.next;
				}
				curr=curr.next;
			}
			if(p1!=null) {
				curr.next=p1;
			}else {
				curr.next=p2;
			}
			MergeTwoSorted mergedList = new MergeTwoSorted();
			mergedList.head = dummy.next;
			Node temp = mergedList.head;
			while (temp != null && temp.next != null) {
				temp = temp.next;
			}
			mergedList.tail = temp;

			return mergedList;
		}
		
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	MergeTwoSorted list1 = new MergeTwoSorted();
	MergeTwoSorted list2 = new MergeTwoSorted();

	System.out.println("Enter no of elements in List 1:");
	int n1 = sc.nextInt();
	System.out.println("Enter sorted elements for List 1:");
	for (int i = 0; i < n1; i++) {
		list1.insert(sc.nextInt());
	}

	System.out.println("Enter no of elements in List 2:");
	int n2 = sc.nextInt();
	System.out.println("Enter sorted elements for List 2:");
	for (int i = 0; i < n2; i++) {
		list2.insert(sc.nextInt());
	}

	MergeTwoSorted result = merge(list1, list2);
	System.out.print("Merged List: ");
	result.display();
	sc.close();

}
}