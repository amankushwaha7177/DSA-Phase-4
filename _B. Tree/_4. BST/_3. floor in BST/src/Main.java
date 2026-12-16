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

    public static int searchBST(Node root, int k) {
        // code here.
        int floor = -1;

        while(root != null){
            if(root.data == k){
                floor = root.data;
                return floor;
            }

            else if(root.data < k){
                floor = root.data;
                root = root.right;
            }

            else{
                root = root.left;
            }
        }

        return floor;
    }
}