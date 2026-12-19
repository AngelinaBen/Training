package day9;
import java.util.*;

class BSTSearch{
	public static class Node {
	    int data;
	    Node left, right;

	    Node(int data) {
	        this.data = data;
	    }
	    static void walk(Node n) {    
	        if (n == null) return;
	        walk(n.left);
	        System.out.print(n.data + " ");
	        walk(n.right);
	    }
	    
	    
	    static Node add(Node root,int val) {
	        if (root == null) {
	            return new Node(val);
	        }
	        if (val < root.data) {
	            root.left = add(root.left, val);
	        } else if (val > root.data) {
	            root.right = add(root.right, val);
	        }
	        return root;
	    }
	    
	    
	    static int search(Node root, int target) {
	    	if(root==null) {
	    		return 0;
	    	}
	    		if(root.data==target) {
	    			return 1;
	    		}else if(target<root.data) {
	    			return search(root.left,target);
	    		}else {
	    			return search(root.right,target);
	    		}
	    	} 
	    

	    public static void main(String[] args) {
	        Node root = null;
	        root = add(root, 10);
	        root = add(root, 50);
	        root=add (root,3);
	        root=add(root,15);
	        walk(root);
	        
	        int result=search(root,50);
	        System.out.println("Found?"+result);
	    }
	}
}


	
