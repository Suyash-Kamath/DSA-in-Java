
import java.util.*;

public class ModifiedLevelOrderTraversal {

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
    public static TreeNode createTree(Scanner sc) {

        // Take input from the user
        System.out.print("Enter the data (-1 for NULL): ");
        int value = sc.nextInt();

        // Base case: If input is -1, return null
        if (value == -1) {
            return null;
        }

        // Create the current node
        TreeNode root = new TreeNode(value);

        // Recursively construct the left subtree
        System.out.println("Going to left of " + root.data);
        root.left = createTree(sc);

        // Recursively construct the right subtree
        System.out.println("Going to right of " + root.data);
        root.right = createTree(sc);

        // Return the root node
        return root;
    }

    // Level Order Traversal (BFS)
    // Visits nodes level by level, from left to right.
    // Uses a Queue data structure (FIFO).
    public static void levelOrder(TreeNode root) {

        // Base case: If tree is empty, return
        if (root == null) {
            return;
        }

        // Create a Queue
        Queue<TreeNode> queue = new LinkedList<>();

        // Insert root node
        queue.add(root);

        // Process nodes until queue becomes empty
        while (!queue.isEmpty()) {

            // Store the number of nodes present at the current level
            int size = queue.size();

            // Process all nodes of the current level
            for (int i = 0; i < size; i++) {

                // Remove the front node
                TreeNode current = queue.poll();

                // Visit the current node
                System.out.print(current.data + " ");

                // Add left child if it exists
                if (current.left != null) {
                    queue.add(current.left);
                }

                // Add right child if it exists
                if (current.right != null) {
                    queue.add(current.right);
                }
            }

            // Current level has been completely traversed
            // Move to a new line
            System.out.println();
        }
    }

    // Modified Level Order Traversal
    // Uses null as a level separator.
    public static void modifiedLevelOrderTraversal(TreeNode root) {

        // Base case: If tree is empty, return
        if (root == null) {
            return;
        }

        // Create a Queue
        Queue<TreeNode> q = new LinkedList<>();

        // Insert root node
        q.offer(root);

        // Insert null as a level separator
        q.offer(null);

        // Main logic
        while (!q.isEmpty()) {

            // Remove the front element
            TreeNode front = q.poll();

            if (front == null) {

                // All nodes of the current level have been processed
                System.out.println();

                // If queue is not empty, insert another separator
                if (!q.isEmpty()) {
                    q.offer(null);
                }

            } else {

                // Valid node: Print its data
                System.out.print(front.data + " ");

                // Check if left child exists
                if (front.left != null) {
                    q.offer(front.left);
                }

                // Check if right child exists
                if (front.right != null) {
                    q.offer(front.right);
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Start constructing the Binary Tree
        TreeNode root = createTree(sc);

        System.out.println("\nLevel Order Traversal:");
        levelOrder(root);

        System.out.println("\nModified Level Order Traversal:");
        modifiedLevelOrderTraversal(root);

        sc.close();
    }
}
