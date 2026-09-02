package Trees;

import org.w3c.dom.Node;

public class CreatingTree {
    int data;//store the value
    Node right;//manages the right child
    Node left;//manages the left child

    CreatingTree(int data) {//Constructor

        this.data = data;
        this.left = null;
        this.right = null;

    }
}


