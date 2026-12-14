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
        System.out.print("Level Order: "+ levelOrder(root));
        ;

    }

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
            result.add(0, level);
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


// DRY RUN:
// Iteration 1: level = [1]
// result = [[1]]
//
// Iteration 2: level = [2, 3]
// result = [[2, 3], [1]]
//
// Iteration 3: level = [4, 5, 6]
// result = [[4, 5, 6], [2, 3], [1]]


// Insert current level at index 0
// This reverses the order of levels (Bottom -> Top)