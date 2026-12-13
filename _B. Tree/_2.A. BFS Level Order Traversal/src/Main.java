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
            result.add(level);
        }

        return result;
    }
}

  /*
                                    COLUMN (X-AXIS)
                            -1          0          +1
                             |          |           |
            ROW 0            |        1 (0,0)       |
                             |       /     \        |
            ROW 1            | 2 (-1,1)     3 (1,1) |
                             |       \     /        |
            ROW 2            |       9 (0,2)        |
                             |       5 (0,2)        |

            Nested TreeMap:
            {
                -1 = { 1 = [2] },
                0 = { 0 = [1], 2 = [5, 9] },
                1 = { 1 = [3] }
            }

            PriorityQueue at (column 0, row 2):
                Insert: 9, 5
                Poll:   5, 9

*/
