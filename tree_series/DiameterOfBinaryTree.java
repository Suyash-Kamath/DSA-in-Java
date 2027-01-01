/*

Diameter -> exists in left sub tree , exist in right sub tree or exist in LST+root+RST

 */
import java.util.*;

public class DiameterOfBinaryTree {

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

    // Method to calculate the height of a Binary Tree
    public static int height(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    // Method to calculate the diameter of a Binary Tree
    public static int diameter(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Diameter of left subtree
        int leftDiameter = diameter(root.left);

        // Diameter of right subtree
        int rightDiameter = diameter(root.right);

        // Diameter passing through the current root
        int currentDiameter = height(root.left) + height(root.right); // dont add +1 here becuase height se you calculate nodes , but we clculate edges for diameter
    // also this could have written int currentDiameter = (height(root.left)-1)+2 + (height(root.right)-1); , +2 is becuse LST and RST jo path me hai root node ke , unko include karnekeliye 2 edges chahiye
        // Return the maximum diameter
        return Math.max(currentDiameter,
                Math.max(leftDiameter, rightDiameter));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Start constructing the Binary Tree
        TreeNode root = createTree(sc);

        // Calculate the diameter
        int result = diameter(root);

        System.out.println("\nDiameter of Binary Tree: " + result);

        sc.close();
    }
}


// T.C is O(n^2)