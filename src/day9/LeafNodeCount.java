package day9;

import day9.TreeNodeCount.Node;

public class LeafNodeCount {
	static class Node{
		int data;
		Node left, right;
		
		Node(int data) { 
			this.data=data; 
		}
	}
	static int Leafcount(Node root){
		int count=0;
		if(root==null) {
			return 0;
		}if (root.left==null && root.right==null){
			return 1;
		}
		return Leafcount(root.left)+Leafcount(root.right);
		
	}

	public static void main(String[] args) {
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		
		int totalc=Leafcount(root);
		System.out.println("Total Leaf Nodes are: "+totalc);
}
}