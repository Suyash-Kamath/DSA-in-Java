
import java.util.*;

public class TargetExistOrNot {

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

    // Check whether target exists using Preorder Traversal (NLR)
    public static boolean targetExist(TreeNode root, int target) {

        // Base case: If tree is empty, return false
        if (root == null) {
            return false;
        }

        // N: Check the current node
        if (root.data == target) {
            return true;
        }

        // L: Search in the left subtree
        boolean left = targetExist(root.left, target);

        // R: Search in the right subtree
        boolean right = targetExist(root.right, target);

        // Return true if target exists in either subtree
        return left || right;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Start constructing the Binary Tree
        TreeNode root = createTree(sc);

        // Target element to search
        int target = 7;

        // Check whether target exists
        boolean result = targetExist(root, target);

        if (result) {
            System.out.println("\nTarget " + target + " exists in the tree.");
        } else {
            System.out.println("\nTarget " + target + " does not exist in the tree.");
        }

        sc.close();
    }
}
