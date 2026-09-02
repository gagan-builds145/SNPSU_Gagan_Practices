package Trees.TreeTraversalalgorithms.DepthFirstSearch;

import java.util.LinkedList;
import java.util.Queue;

public class Node {
    int data;
    Node right;
    Node left;

    Node(int data ){
        this.data= data;
        this.right = null;
        this.left = null;
    }

    static void DFS(Node root) {
        if (root == null) {
            return;
        }
        // for preorder
        // System.out.println(root.data + "");
        DFS(root.left);
        //for inoder
        System.out.print(root.data + " ");
        DFS(root.right);
        // for the Postorder
        // System.out.println(root.data + "");
    }
    static void BFS(Node root){
        if (root==null){
            return;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {

            Node current = queue.remove();

            System.out.print( current.data+ " ");

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

    }

    static void main(String[] args) {
        Node N1= new Node(1);
        N1.left =new Node(2);
        N1.right = new Node(3);
        N1.left.left = new Node (4);
        N1.left.right = new Node(5);
        N1.right.left= new Node(6);
        N1.right.right=new Node(7);
        
        DFS(N1);
        System.out.println("");
        BFS(N1);

    }
}