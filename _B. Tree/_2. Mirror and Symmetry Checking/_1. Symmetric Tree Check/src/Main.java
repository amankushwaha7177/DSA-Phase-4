import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Main {

    // Node class
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static void main(String[] args) {

        // Manually create the tree
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(2);

        root.left.left = new Node(3);
        root.left.right = new Node(4);

        root.right.left = new Node(4);
        root.right.right = new Node(3);

        // Traversals
        System.out.print("Level Order: "+ isSymmetric(root));
    }

    public static boolean isSymmetric(Node root) {
        return check(root.left, root.right);
    }
    public static boolean check(Node left, Node right){
        if(left == null && right == null) {  // BC : need to stop
            return true;
        }

        if(left == null || right == null){  // BC : Need to stop
            return false;
        }

        // if(left.val == right.val){      --> can t wirte because it will pause recursion for further children
        //     return true;
        // }

        if(left.data != right.data){
            return false;
        }


        // Compare outer children:
        // Left subtree's left child with right subtree's right child
        boolean outer = check(left.left, right.right);

        // Compare inner children:
        // Left subtree's right child with right subtree's left child
        boolean inner = check(left.right, right.left);

        return outer && inner;
    }
}

/*
                1
              /   \
             2      2
            / \    / \
           3   4   4  3
*/