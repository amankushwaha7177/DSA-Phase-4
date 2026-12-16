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
        System.out.println(depth(root));
    }

    public static int depth(Node root){
        if(root == null){
            return 0;
        }

        // postorder
        int leftHeight = depth(root.left);
        int rightHeight = depth(root.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }
}

/*
              1
             / \
            2   3
               / \
              4   6
             /
            5      = 4
*/