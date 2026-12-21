import java.util.ArrayList;
import java.util.List;

public class Inorder {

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
        Node root = new Node(4);

        root.left = new Node(2);
        root.right = new Node(6);

        root.left.left = new Node(1);
        root.left.right = new Node(3);

        root.right.left = new Node(5);
        root.right.right = new Node(7);

        // Traversals
        List<Integer> result = new ArrayList<>();
        Inorder(root, result);
        System.out.print("Level Order: "+ result);
        ;

    }

    public static void Inorder(Node root, List<Integer> result) {

        while (root != null) {
            if (root.left == null) {
                // visit root + go right
                result.add(root.data);
                root = root.right;
            } else {
                // if left existing -> Then we can not directly go on it.
                // becase after goin on next node we can not come back to this node
                // but we need to come back here for root visit(2nd attempt) + right visit(3rd attempt)
                Node temp = root.left;

                while (temp.right != null && temp.right != root) {
                    temp = temp.right;
                }


                // If wire does not exist + Means its its first time we are on this root node.
                // we are unsafe to move from root to left.
                // so first create thread to reach this root again.
                if (temp.right == null) {
                    temp.right = root;

                    root = root.left; // then only move left.
                    // now we can reach again safely on this node.
                }


                // if wire exist + Means its 2nd Visit of root node  so print node
                // remove wire
                // now this time move right because [left✔ -> root✔ -> right]
                if (temp.right == root) {
                    result.add(root.data);
                    temp.right = null;
                    root = root.right;
                }
            }
        }
    }
}

/*
                1
              /   \
             2     3
            / \     \
           4   5     6
*/