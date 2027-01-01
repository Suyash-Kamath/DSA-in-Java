

/*

A Sum tree is a binary tree in which the value of every nonleaf node is equal to the sum of all nodes present 
in its left and right subtree, an empty tree and a leaf node are also considered as Sum Trees .

 */


// Bottom up approach use karte hai dost , samjhaa kya
// LST valid hai ki nahi, RST valid hai ki nahi and then Current node ki value -> Sum tree ko follow karte hai ki nahi 
//


// sum ko upar bhejte wakt , * 2 bhi kar sakte instead of doing subtree ka root node  + lst + rst 

import java.util.*;

public class SumTree {

    static class Node {

        int data;
        Node left;
        Node right;

        Node(int value) {
            this.data = value;
            this.left = null;
            this.right = null;
        }
    }

    // Pair class
    static class Pair {

        int sum;
        boolean isSumTree;

        Pair(int sum, boolean isSumTree) {
            this.sum = sum;
            this.isSumTree = isSumTree;
        }
    }

    // Create Binary Tree
    public static Node createTree(Scanner sc) {

        System.out.print("Enter data (-1 for NULL): ");
        int value = sc.nextInt();

        if (value == -1) {
            return null;
        }

        Node root = new Node(value);

        System.out.println("Going to left of " + root.data);
        root.left = createTree(sc);

        System.out.println("Going to right of " + root.data);
        root.right = createTree(sc);

        return root;
    }

    // Bottom-up approach: LRN
    public static Pair isSum(Node root) {

        // Base case: Empty tree
        if (root == null) {
            return new Pair(0, true);
        }

        // Base case: Leaf node
        if (root.left == null && root.right == null) {
            return new Pair(root.data, true);
        }

        // L: Left subtree
        Pair left = isSum(root.left);

        // R: Right subtree
        Pair right = isSum(root.right);

        // N: Current node

        int subtreeSum = root.data + left.sum + right.sum;

        boolean currentNodeCheck =
                root.data == left.sum + right.sum;

        boolean isSumTree =
                left.isSumTree &&
                right.isSumTree &&
                currentNodeCheck;

        return new Pair(subtreeSum, isSumTree);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node root = createTree(sc);

        Pair result = isSum(root);

        if (result.isSumTree) {
            System.out.println("\nBinary Tree is a Sum Tree.");
        } else {
            System.out.println("\nBinary Tree is NOT a Sum Tree.");
        }

        sc.close();
    }
}
