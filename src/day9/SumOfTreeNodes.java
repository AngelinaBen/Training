package day9;


public class SumOfTreeNodes {
	static class Node{
		int data;
		Node left, right;
		
		Node(int data) { 
			this.data=data; 
		}
	}
	static int sumtree(Node root){
		int sum=0;
		if(root==null) {
			return 0;
		}
		return root.data+sumtree(root.left)+sumtree(root.right);
		
	}

	public static void main(String[] args) {
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		
		int totalsum=sumtree(root);
		System.out.println("Sum of tree nodes are: "+totalsum);
}
}