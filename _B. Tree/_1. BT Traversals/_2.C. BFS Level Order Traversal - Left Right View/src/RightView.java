import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class RightView {
    static class Node {   // cant public only 1 public class is allowed as public in file
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class Pair{    // cant public only 1 public class is allowed
        int col;
        Node node;
        Pair(int col, Node node){
            this.col = col;
            this.node = node;
        }
    }
    public static void main(String[] args) {
        // Manually create the tree
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.right = new Node(9);

        root.right.left = new Node(5);

        // Traversals
        System.out.print("Level Order: "+ topView(root));
    }


    public static ArrayList<Integer> topView(Node root) {
        ArrayList<Integer> result = new ArrayList<>();
        if(root == null) return result;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int size = q.size();

            for(int i=0; i< size; i++){
                Node poppedNode = q.poll();

                if(i==size-1){
                    result.add(poppedNode.data);
                }

                if(poppedNode.left != null) q.add(poppedNode.left);
                if(poppedNode.right != null) q.add(poppedNode.right);
            }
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
            Ans : [1, 3, 5]
 */