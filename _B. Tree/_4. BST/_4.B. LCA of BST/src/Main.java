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
    public static Node lca(Node root, Node p, Node q){
        while(root != null){
            if(p.data < root.data && q.data < root.data){ // both are at left side
                root = root.left;
            }

            else if(p.data > root.data && q.data > root.data){ // both are at right side
                root = root.right;
            }

            else{            // both separating in 2 direction - this is the LCA
                ans = root;  // when p < root < q    |    p > root > q    |   p == root or q == root
                return ans;
            }
        }

        return ans;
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