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

    public static Node ans = null;
    public static int lca(Node root, Node p, Node q){
        if(root == null){
            return 0;
        }

        int left = lca(root.left, p, q);
        int right = lca(root.right, p, q);

        int itself = 0;
        if(root == p || root == q){
            itself = 1;
        }

        int total = left + itself + right;
        if(total == 2 && ans == null){   // in recursion we are going bottom to top so first node that
            ans = root;                  // has both p,q will be lca. Going more top will give incrrect node.
        }                                // so we will not override our ans by top node because they will also
                                         // have these 2 as children too.

        return total;
    }

    public static void main(String[] args) {
                /*
                   7
                  / \
                 3   15
                     / \
                    9  20
        */
        Node root = new Node(7);
        root.left = new Node(3);
        root.right = new Node(15);
        root.right.left = new Node(9);
        root.right.right = new Node(20);

        lca(root, root.right.left, root.right.right);
        System.out.println(ans.data);
    }
}