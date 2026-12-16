public class BST {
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
        Node root = new Node(5);

        root.left = new Node(1);
        root.right = new Node(7);

        root.left.right = new Node(2);

        root.left.right.right = new Node(3);
        System.out.println(searchBST(root, 6));
    }

    public static boolean searchBST(Node root, int val) {
        if(root == null) return false;
        while(root != null){
            if(root.data == val){
                return true;
            }

            else if(root.data > val){
                root = root.left;
            }

            else{
                root = root.right;
            }
        }

        return false;
    }
}