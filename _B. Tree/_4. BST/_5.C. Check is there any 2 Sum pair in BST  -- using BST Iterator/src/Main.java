import java.util.Stack;

class BSTIterator {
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

    public Stack<Node> s = new Stack<>();

    public void pushAllLeft(Node root) {
        while (root != null) {
            s.push(root);
            root = root.left;
        }
    }

    public int next() {
        Node popped = s.pop();
        if (popped.right != null) {
            pushAllLeft(popped.right);
        }

        return popped.data;
    }

    public boolean hasNext() {
        return !s.isEmpty();
    }

    public void pushAllRight(Node root) {
        while (root != null) {
            s.push(root);
            root = root.right;
        }
    }

    public int before() {
        Node popped = s.pop();
        if (popped.left != null) {
            pushAllRight(popped.left);
        }

        return popped.data;
    }

    public boolean hasBefore() {
        return !s.isEmpty();
    }

}

public class Main{

    public static boolean check2Sum(BSTIterator.Node root, int k){
        BSTIterator it1 = new BSTIterator();
        it1.pushAllLeft(root);
//        System.out.println(it.hasNext());
//        System.out.println(it.next());


        BSTIterator it2 = new BSTIterator();
        it2.pushAllRight(root);
//        System.out.println(it2.hasBefore());
//        System.out.println(it2.before());

        int a = it1.next();
        int b = it2.before();

        while(a < b){       // when a > b means we crossed limits of pointers.
            int sum = a + b;
            if(sum == 10){
                return true;
            }
            else if( sum < 10){
                a = it1.next();
            }
            else{
                b = it2.before();
            }
        }

        return false;
    }
    public static void main(String[] args) {
        /*
                   7
                  / \
                 3   15
                     / \
                    9  20
         Inorder: [3, 7, 9, 15, 20]
        */
        BSTIterator.Node root = new BSTIterator.Node(7);
        root.left = new BSTIterator.Node(3);
        root.right = new BSTIterator.Node(15);
        root.right.left = new BSTIterator.Node(9);
        root.right.right = new BSTIterator.Node(20);

        System.out.println(check2Sum(root, 10));


    }
}

