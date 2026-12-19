package day9;
import java.util.*;


public class HeightOfTree {
	static class Node{
		int data;
		Node left, right;
		
		Node(int data) { 
			this.data=data; 
		}
	}
	
	static int htree(Node root){

		if(root==null) 
			return 0;
		return 1+Math.max(htree(root.left), htree(root.right));
		
	}

	public static void main(String[] args) {
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		
		int height=htree(root);
		System.out.println("Height is: "+height);

}
}
