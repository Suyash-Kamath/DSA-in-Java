// iterative aproach

/*
import java.util.*;

public class LowestCommonAncestorOfBinaryTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node lowestCommonAncestor(Node root, Node p, Node q) {

        if (root == null) return null;

        // Store parent of every node
        Map<Node, Node> parent = new HashMap<>();

        Stack<Node> stack = new Stack<>();

        parent.put(root, null);
        stack.push(root);

        // Iterative traversal
        while (!stack.isEmpty()) {

            Node current = stack.pop();

            if (current.left != null) {
                parent.put(current.left, current);
                stack.push(current.left);
            }

            if (current.right != null) {
                parent.put(current.right, current);
                stack.push(current.right);
            }

            if (parent.containsKey(p) && parent.containsKey(q)) {
                break;
            }
        }

        // Store all ancestors of p
        Set<Node> ancestors = new HashSet<>();

        while (p != null) {
            ancestors.add(p);
            p = parent.get(p);
        }

        // Find first common ancestor of q
        while (q != null) {

            if (ancestors.contains(q)) {
                return q;
            }

            q = parent.get(q);
        }

        return null;
    }

    public static void main(String[] args) {

        Node root = new Node(3);
        root.left = new Node(5);
        root.right = new Node(1);

        root.left.left = new Node(6);
        root.left.right = new Node(2);

        root.right.left = new Node(0);
        root.right.right = new Node(8);

        root.left.right.left = new Node(7);
        root.left.right.right = new Node(4);

        Node p = root.left;
        Node q = root.right;

        Node ans = lowestCommonAncestor(root, p, q);

        System.out.println(ans != null ? ans.data : -1);
    }
}

*/

/*  Recursive apparoach */

// Note ; Ek node khud ka bhi ancestor ho sakti hai  , say p=5 and q=8 , so 1->2->5->8 then 5 is ancestor of 5 as well as 8

// find node , if we get then upar bhejunga ki I got the node and uski data se LCA nikaal lunga and jo node mil gaya , uski data value send kardenaa

// Using LRN

// agar lst and rst se p and q wale node aa rahe hai then it means dono taraf se value merge , it means 1st common ancestor or overlapping node

// there can be multiple cases of lowest common ancestor, so one case can be in the root node left subtree contains P and right subtree contains Q and in case to root node has left subtree as Q and right subtree has P and in case three root node has P and Q in left subtree and in case four and in case four we have P and Q in the right subtree or Q comes before P


/*
public class LowestCommonAncestorOfBinaryTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node lowestCommonAncestor(Node root, Node p, Node q) {

        // Base case
        if (root == null) {
            return null;
        }

        // If current node is either p or q
        if (root == p || root == q) {
            return root;
        }

        // L - Left
        Node left = lowestCommonAncestor(root.left, p, q);

        // R - Right
        Node right = lowestCommonAncestor(root.right, p, q);

        // N - Node

        // Both subtrees returned a node
        if (left != null && right != null) {
            return root;
        }

        // Propagate whichever node was found
        if (left != null) {
            return left;
        }

        return right;
    }

    public static void main(String[] args) {

        Node root = new Node(3);
        root.left = new Node(5);
        root.right = new Node(1);

        root.left.left = new Node(6);
        root.left.right = new Node(2);

        root.right.left = new Node(0);
        root.right.right = new Node(8);

        Node p = root.left;
        Node q = root.right;

        Node ans = lowestCommonAncestor(root, p, q);

        System.out.println(ans != null ? ans.data : -1);
    }
}
*/

// Using NLR


public class LowestCommonAncestorOfBinaryTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node lowestCommonAncestor(Node root, Node p, Node q) {

        // N - Node
        if (root == null) {
            return null;
        }

        if (root == p || root == q) {
            return root;
        }

        // L - Left
        Node left = lowestCommonAncestor(root.left, p, q);

        // R - Right
        Node right = lowestCommonAncestor(root.right, p, q);

        if (left == null && right == null) {
            return null;
        }
        
        else  if (left != null && right == null) {
            return left;
        }
        else  if (left == null && right != null) {
            return right;
        }

        else{
            // left!=null and right !=null
            return root ;
        }
    }

    public static void main(String[] args) {

        Node root = new Node(3);
        root.left = new Node(5);
        root.right = new Node(1);

        root.left.left = new Node(6);
        root.left.right = new Node(2);

        root.right.left = new Node(0);
        root.right.right = new Node(8);

        Node p = root.left;
        Node q = root.right;

        Node ans = lowestCommonAncestor(root, p, q);

        System.out.println(ans != null ? ans.data : -1);
    }
}



