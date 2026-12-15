package day5;

class LinkedList2 {
static class Node{
	int val;
	Node next;
	Node(int val){
		this.val=val;
	}
}public static void main(String[] args) {
	
	Node head=build(10,20,30);
	display(head);
}
static Node build(int ...values) {
	Node head=null,tail=null;
	for(int value: values) {
		Node node=new Node(value);
		if(head==null) head=node;
		else {tail.next=node;
	}tail=node;
} return head;
} 
static void display(Node head) {
	if(head==null) {
		System.out.println("empty"); return ;
	}
	Node curr=head;
	do {
		System.out.println(curr.val);
		curr=curr.next;
	}while(curr!=null);
	System.out.println();
}
}