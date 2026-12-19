package day9;
import java.util.*;


public class MaxOfTree {
	static class Node{
		int data;
		Node left, right;
		
		Node(int data) { 
			this.data=data; 
		}
	}
	
	static int maxt(Node root){

		if(root==null) {
		return Integer.MIN_VALUE;
		}
		int leftmax=maxt(root.left);
		int rightmax=maxt(root.right);
		return Math.max(root.data, Math.max(leftmax,rightmax));
		
	}

	public static void main(String[] args) {
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		
		int maxval=maxt(root);
		System.out.println("Max value is: "+maxval);

}
}