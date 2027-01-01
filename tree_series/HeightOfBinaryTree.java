
import java.util.*;

public class HeightOfBinaryTree {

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

    // Method to calculate the height (maximum depth) of a Binary Tree
    public static int height(TreeNode root) {

        // Base case: If tree is empty, return 0
        if (root == null) {
            return 0;
        }

        // Calculate the height of the left subtree
        int leftHeight = height(root.left);

        // Calculate the height of the right subtree
        int rightHeight = height(root.right);

        // Return maximum height + 1 for the current node
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Start constructing the Binary Tree
        TreeNode root = createTree(sc);

        // Calculate the height of the Binary Tree
        int result = height(root);

        System.out.println("\nHeight of Binary Tree: " + result);

        sc.close();
    }
}
