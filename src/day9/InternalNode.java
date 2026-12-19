package day9;
import java.util.*;


public class InternalNode {
	static class Node{
		int data;
		Node left, right;
		
		Node(int data) { 
			this.data=data; 
		}
	}
	
	static int internal(Node root){

		if(root==null || (root.left==null && root.right==null)) {
		return 0;
		}
		return 1+ internal(root.left)+ internal(root.right);
		
	}

	public static void main(String[] args) {
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		
		int val=internal(root);
		System.out.println("Internal nodes are this much: "+val);

}
}