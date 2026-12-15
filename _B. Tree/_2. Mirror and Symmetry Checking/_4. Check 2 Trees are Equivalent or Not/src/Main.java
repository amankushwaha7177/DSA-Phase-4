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

        root.left.left = new Node(4);
        root.left.left.left = new Node(5);


        // Manually create the tree2
        Node root2 = new Node(1);

        root2.left = new Node(3);
        root2.right = new Node(2);

        root2.right.left = new Node(4);
        root2.right.left.left = new Node(5);

        System.out.println(equivalent(root, root2));
    }

    public static boolean equivalent(Node left, Node right){
        if(left == null && right == null){
            return true;
        }

        if(left == null || right == null){
            return false; // definetly false
        }

        if(left.data != right.data){
            return false;
        }

        boolean noFlip = equivalent(left.left, right.left) && equivalent(left.right, right.right);
        boolean withflip = equivalent(left.left, right.right) && equivalent(left.right, right.left);

        return noFlip || withflip;
    }
}