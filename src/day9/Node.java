package day9;

/* void x() {
	System.out.println("Adress of the object is: "+this);
}
public static void main(String[] args) {
	Misc m1=new Misc();
	m1.x();
	
	Misc m2=new Misc();
	m2.x();
	
	Misc m3=new Misc();
	m3.x();
	*/
	public class Node {
	    int data;
	    Node left, right;

	    Node(int data) {
	        this.data = data;
	    }
	    
	    
	    
	    
	    static void walk(Node n) {     //inorder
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
	    

	    public static void main(String[] args) {
	        Node root = null;
	        root = add(root, 10);
	        root = add(root, 50);
	        root=add (root,3);
	        root=add(root,15);
	        walk(root);
	    }
	}
	
