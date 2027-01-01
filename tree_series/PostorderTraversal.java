
import java.util.*;

public class PostorderTraversal {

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

    // Postorder Traversal (  Left -> Right -> Root)
    public static void postorder(TreeNode root) {

        // Base case: If tree is empty, return
        if (root == null) {
            return;
        }

        
        // Visit the left subtree
        postorder(root.left);


        // Visit the right subtree
        postorder(root.right);
        
        // Visit the current node
        System.out.print(root.data + " ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Start constructing the Binary Tree
        TreeNode root = createTree(sc);

        System.out.println(" Postorder Traversal:");
        postorder(root);

        sc.close();
    }
}
