import java.util.LinkedList;
import java.util.Queue;

public class Main {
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
        // Manually create the tree 1
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.right.left = new Node(4);
        root.right.right = new Node(6);

        root.right.left.left = new Node(5);
        System.out.println(minDepth(root));
    }

    public static int minDepth(Node root) {
        if(root == null) return 0;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int depth = 1;

        while(!q.isEmpty()){
            int levelSize = q.size();

            for(int i=0; i< levelSize; i++){
                Node poppedNode = q.poll();

                if(poppedNode.left == null && poppedNode.right == null){
                    return depth;
                }

                if(poppedNode.left != null) q.add(poppedNode.left);
                if(poppedNode.right != null) q.add(poppedNode.right);
            }

            depth++;
        }

        return depth;
    }
}

/*
              1
             / \
            2   3
               / \
              4   6
             /
            5      minDepth = 2
*/