import java.util.*;

class Node {   // cant public only 1 public class is allowed as public in file
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Pair{    // cant public only 1 public class is allowed
    int col;
    int row;
    Node node;
    Pair(int col, int row, Node node){
        this.col = col;
        this.row = row;
        this.node = node;
    }
}

public class Main {
    public static void main(String[] args) {
        // Manually create the tree
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.right = new Node(9);

        root.right.left = new Node(5);

        // Traversals
        System.out.print("Level Order: "+ verticalTraversal(root));
    }


    public static List<List<Integer>> verticalTraversal(Node root) {
        List<List<Integer>> finalResult = new ArrayList<>();

        // col             // row
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> result = new TreeMap<>();

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0,0, root));

        while(!q.isEmpty()){
            // pop pair and put in result
            Pair poppedPair = q.poll();
            int col = poppedPair.col;
            int row = poppedPair.row;
            Node node = poppedPair.node;

            // Create column if it doesn't exist
            result.putIfAbsent(col, new TreeMap<>());
            // now col is available  -> // Create row if it doesn't exist
            result.get(col).putIfAbsent(row, new PriorityQueue<>());
            // now col+row both avlb -> // add value now
            result.get(col).get(row).add(node.data);


            // push children in q.
            if(node.left != null) q.add(new Pair(col-1, row+1, node.left));
            if(node.right != null) q.add(new Pair(col+1, row+1, node.right));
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
                Poll:   5, 9 */

        // Now we will iterate Each col 1by1
        for(TreeMap<Integer, PriorityQueue<Integer>> oneColumn : result.values()){
            // For This Col (vertical) create a List.
            List<Integer> list = new ArrayList<>();

            for( PriorityQueue<Integer>  oneRow: oneColumn.values()) {
                // check if any row have multiple values for this col
                while(!oneRow.isEmpty()){
                    list.add(oneRow.poll());
                }
            }

            finalResult.add(list);
        }

        return finalResult;
    }
}

/*
[
    [2],
    [1, 5, 9],
    [3]
]
 */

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
