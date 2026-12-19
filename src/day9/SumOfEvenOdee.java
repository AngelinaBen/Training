package day9;


public class SumOfEvenOdee {
	static class Node{
		int data;
		Node left, right;
		
		Node(int data) { 
			this.data=data; 
		}
	}
	static int sume=0;
	static int sumo=0;
	static void sumtree(Node root){

		if(root==null) {
			return;
		}if(root.data%2==0) {
			sume+=root.data;
		}else {
			sumo+=root.data;
		}
		sumtree(root.left);
		sumtree(root.right);
		
	}

	public static void main(String[] args) {
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		
		sumtree(root);
		System.out.println("Sum of Odd tree nodes are: "+sumo);
		System.out.println("Sum of Even tree nodes are: "+sume);

}
}
