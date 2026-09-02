package Trees.TreeTraversalalgorithms.DepthFirstSearch;

public class BinaryTree {

    int data;
    BinaryTree right;
    BinaryTree left;

    BinaryTree(int data) {
        this.data = data;
        this.right = null;
        this.left = null;
    }

    public static void main(String[] args) {

        BinaryTree root = new BinaryTree(10);

        root.right = new BinaryTree(20);
        root.left = new BinaryTree(30);

        root.left.left = new BinaryTree(40);
        root.left.right = new BinaryTree(45);

        root.right.right = new BinaryTree(50);
        root.right.left = new BinaryTree(55);
    }
}