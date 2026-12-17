package day7;

public class StackDemo2 {
	
	static class Node{
		int data;
		Node next;
		Node(int data) { this.data=data;
	}
	}
static Node top=null;
static int count=0;

static void push(int x) {
	Node n=new Node(x);
	n.next=top;
	top=n;
	count++;
}
static void pop() {
	if(top==null) {
		System.out.println("Stack is empty");
		return;
	}System.out.println("Popped: "+top.data);
	top=top.next;
	count--;
}
static void peek() {
	if(top==null) System.out.println("stack empty");
	else System.out.println("Top: "+top.data);
}

static boolean isEmpty() { return top==null;}
static int size() { 
	return count; 
	}

static void display() {
	if(top==null) {
		System.out.println("Stack is empty");
		
}
	Node temp=top;
System.out.println("Stack elements are: ");
while(temp!=null) {
	System.out.println(temp.data+"->");
	temp=temp.next;
}



}public static void main(String[] args) {
	push(10); push(20); push(300);
	display();
	pop();
	display();
	peek();
}
}
