import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;


public class BottomView {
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

        ArrayList<Integer> finalResult = new ArrayList<>();

        TreeMap<Integer, Integer> result = new TreeMap<>();

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0, root));

        while(!q.isEmpty()){
            // pop pair and put in result
            Pair poppedPair = q.poll();
            int col = poppedPair.col;
            Node node = poppedPair.node;


            // if(!result.containsKey(col)){
                result.put(col, node.data);
            // }


            // push children in q.
            if(node.left != null) q.add(new Pair(col-1, node.left));
            if(node.right != null) q.add(new Pair(col+1, node.right));
        }


        // Now we will iterate Each col 1by1
        for(int val : result.values()){
            finalResult.add(val);
        }


        return finalResult;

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
            Ans : [2, 5, 3]
 */