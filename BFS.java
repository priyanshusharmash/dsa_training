import java.util.Queue;
import java.util.LinkedList;

class Node{
		int val;
		Node left,right;
		Node(int val){
			this.val = val;
		}
		
	}
public class BFS{
	
	
	
	public static void main(String[] args){
		Node root = new Node(10);
		root.left = new Node(9);
		root.left.left = new Node(5);
		root.left.right = new Node(6);
		root.right = new Node(12);
		root.right.left=new Node(11);
		root.right.right = new Node(13);
		boolean present = bfs(root,6);
		System.out.print(present);
	}
	private static boolean bfs(Node root,int target){
		if(root==null) return false;
		Queue<Node> queue = new LinkedList<>();
		queue.add(root);
		while(!queue.isEmpty()){
			Node current = queue.poll();
			if(current.val == target) return true;
			if(root.left!=null) queue.add(current.left);
			if(root.right!=null) queue.add(current.right);
		}
		return false;
	}
	
}