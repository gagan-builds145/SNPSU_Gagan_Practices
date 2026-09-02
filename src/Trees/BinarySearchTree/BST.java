//package Trees.BinarySearchTree;
//class Node{
//    int data ;
//    Node left;
//    Node right;
//
//    Node(int data){
//        this.data = data;
//        this.right= null;
//        this.left= null;
//    }
//}
//public class BST {
//    Node root=null;
//    BST(){
//        root=null;
//    }
//    private Node insertRec(Node root,int key){
//        if (root==null){
//            return new Node(key);
//        }
//        if(key< root.data){
//            root.left = insertRec(root.left, key);
//        }else if(key>root.data){
//            root.right= insertRec(root.right,key);
//        }
//    }
//    void instert(int key){
//        insertRec(root , key);
//    }
//    boolean searchRec(Node root)
//}
//class Driver{
//    static void main(String[] args) {
//        BST b1 = new BST();
//        b1.instert(100);
//        b1.instert(50);
//        b1.instert(180);
//        b1.instert(80);
//        b1.instert(70);
//
//    }
//}