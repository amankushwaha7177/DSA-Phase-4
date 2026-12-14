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
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.right = new Node(6);

        // Traversals
        System.out.println("Level Order: "+ levelOrder(root));
        invert(root);
        System.out.print("Level Order: "+ levelOrder(root));

    }

    public static void invert(Node root){
        if(root == null) return;

        Node temp = root.left;      //  Store the original left subtree
        root.left = root.right;     // Swap left and right children
        root.right = temp;          // Put original left subtree on the right

        invert(root.left);          // Recursively invert the left subtree
        invert(root.right);         // Recursively invert the right subtree
    }

    /*
    Logic :
    1. when we swap children of root, their children also shifts side.
    2. so if we swap every children of parent tree will be inverted.
    */

    public static List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> result = new ArrayList<>();

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        if(root == null) return result;

        while(!q.isEmpty()){
            int levelSize = q.size();
            List<Integer> level = new ArrayList<>();

            for(int i=0; i < levelSize; i++){
                Node poppedNode = q.poll();
                level.add(poppedNode.data);

                if(poppedNode.left != null){
                    q.add(poppedNode.left);
                }

                if(poppedNode.right != null){
                    q.add(poppedNode.right);
                }
            }
            result.add(level);
        }

        return result;
    }
}

/*
                1
              /   \
             2     3
            / \     \
           4   5     6
*/

/*
                1
              /   \
             3     2
            / \    / \
           6       5  4
*/
