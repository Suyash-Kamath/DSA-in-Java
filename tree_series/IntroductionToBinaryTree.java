
import java.util.*;

public class IntroductionToBinaryTree {

    // TreeNode class represents an individual node in a Binary Tree
    static class TreeNode {

        int data;
        TreeNode left;
        TreeNode right;

        // Constructor to initialize a new TreeNode
        TreeNode(int value) {
            this.data = value;
            this.left = null;
            this.right = null;
        }
    }

    // Method to create a Binary Tree recursively
    // Returns the root node of the constructed tree
    public static TreeNode createTree(Scanner sc) {

        // Take input from the user
        System.out.print("Enter the data (-1 for NULL): ");
        int value = sc.nextInt();

        // Base case:
        // If input is -1, there is no node to create.
        // Return null to indicate an empty node.
        if (value == -1) {
            return null;
        }

        // Recursive case:
        // Create the current node.
        // This is the one case we handle ourselves.
        TreeNode root = new TreeNode(value);

        // Recursively construct the left subtree
        System.out.println("Going to left of " + root.data);
        root.left = createTree(sc);

        // Recursively construct the right subtree
        System.out.println("Going to right of " + root.data);
        root.right = createTree(sc);

        // Return the root node of the current subtree
        return root;
    }

    
// Level Order Traversal (BFS)
// Visits nodes level by level, from left to right.
// Uses a Queue data structure (FIFO).

public static void levelOrder(TreeNode root) {

    // Base case: If the tree is empty, return
    if (root == null) {
        return;
    }

    // Create a Queue to store nodes
    Queue<TreeNode> queue = new LinkedList<>();

    // Insert the root node into the queue
    queue.add(root);

    // Process nodes until the queue becomes empty
    while (!queue.isEmpty()) {

        // Remove the front node from the queue
        TreeNode current = queue.poll();

        // Visit the current node
        System.out.print(current.data + " ");

        // Add the left child to the queue if it exists
        if (current.left != null) {
            queue.add(current.left);
        }

        // Add the right child to the queue if it exists
        if (current.right != null) {
            queue.add(current.right);
        }
    }
}


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Start constructing the Binary Tree
        TreeNode root = createTree(sc);

        sc.close();

        levelOrder(root);
    }
}
