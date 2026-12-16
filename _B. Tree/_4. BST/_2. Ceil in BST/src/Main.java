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
        Node root = new Node(5);

        root.left = new Node(1);
        root.right = new Node(7);

        root.left.right = new Node(2);

        root.left.right.right = new Node(3);

        System.out.println(searchBST(root, 4));
    }

    public static int searchBST(Node root, int x) {
        int ceil = -1;
        while(root != null){
            if(root.data == x){
                ceil = root.data;
                return ceil;
            }

            else if(root.data > x){
                ceil = root.data;
                root = root.left;
            }

            else{
                root = root.right;
            }
        }

        return ceil;
    }
}