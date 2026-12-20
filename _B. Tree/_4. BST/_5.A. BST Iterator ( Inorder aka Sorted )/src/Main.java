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

 }

 public class Main{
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

        BSTIterator it = new BSTIterator();
        it.pushAllLeft(root);

        System.out.println(it.hasNext());
        System.out.println(it.next());
    }
}

/*
📌 GOAL:
Design a class to iterate through a BST in **sorted order** (inorder traversal):
    - next()     → returns the next smallest element
    - hasNext()  → returns true if elements remain


🕒 TIME COMPLEXITY:
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
- `hasNext()` → O(1) ✅
    Just checks if stack is empty.

- `next()` → O(1) *amortized* ✅
    Each node is pushed and popped **once**.

🔁 Total time over N calls to next() = O(N)
    → Each node visited once ⇒ O(1) amortized per `next()` call.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📦 SPACE COMPLEXITY:

- O(H) → where H is height of the BST
    - Stack holds at most one path from root to leaf.
    - Balanced BST: O(log N)
    - Skewed BST: O(N)
 */


/*
✅ Example:
         7
        / \
       3   15
           / \
          9  20

Inorder Traversal: 3 → 7 → 9 → 15 → 20

Stack Trace:
- Initially: push(7), push(3) → Stack: [3, 7]
- next() → pop 3 → Stack: [7]
- next() → pop 7 → push(15), push(9) → Stack: [9, 15]
- ... and so on.
 */