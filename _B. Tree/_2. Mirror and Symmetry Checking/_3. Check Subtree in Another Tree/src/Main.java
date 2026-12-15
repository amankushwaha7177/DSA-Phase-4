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
        Node root = new Node(3);

        root.left = new Node(4);
        root.right = new Node(5);

        root.left.left = new Node(1);
        root.left.right = new Node(2);


        // Manually create the subtree
        Node subTree = new Node(4);

        subTree.left = new Node(1);
        subTree.right = new Node(2);

        // Traversals
        System.out.print("Level Order: "+ checkSubtree(root, subTree));
    }

    public static boolean checkSubtree(Node root, Node subTree){
        if(root == null){
            return false; // if searching reached null still subTree root not found.
        }

        if(root.data == subTree.data){
            boolean isExist = identical(root, subTree);

            if(isExist){
                return true;
            }
            else{
                // dont return false now.
                // lets go in its left / right children
            }
        }


        boolean searchInLeft = checkSubtree(root.left, subTree);
        boolean searchInRight = checkSubtree(root.right, subTree);

        return searchInLeft || searchInRight;
        // if either side subTree found and exist then fine return True.
    }

    public static boolean identical(Node left, Node right){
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


        // Compare left children of both:
        // Left subtree's left child with right subtree's left child
        boolean checkLeft = identical(left.left, right.left);

        // Compare right children of both:
        // Left subtree's right child with right subtree's right child
        boolean checkRight = identical(left.right, right.right);

        return checkLeft && checkRight;
    }
}

/*
                1
              /   \
             2     2
            / \   /  \
           3   4  3   4
*/