// Two Binary Trees are same if they are structurally identical and nodes have the same value
// this is traversal game


import java.util.*;

public class CheckIfBinaryTreesAreIdentical {

    // TreeNode class
    static class TreeNode {

        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.data = value;
            this.left = null;
            this.right = null;
        }
    }

    // Method to create a Binary Tree recursively
    public static TreeNode createTree(Scanner sc) {

        System.out.print("Enter data (-1 for NULL): ");
        int value = sc.nextInt();

        if (value == -1) {
            return null;
        }

        TreeNode root = new TreeNode(value);

        System.out.println("Going to left of " + root.data);
        root.left = createTree(sc);

        System.out.println("Going to right of " + root.data);
        root.right = createTree(sc);

        return root;
    }

    // Check whether two Binary Trees are identical
    // NLR: Node -> Left -> Right
    public static boolean isIdentical(TreeNode root1, TreeNode root2) {

        // Base case: Both nodes are NULL
        if (root1 == null && root2 == null) {
            return true;
        }

        // If only one node is NULL
        if (root1 == null || root2 == null) {
            return false;
        }

        // N: Compare current nodes
        if (root1.data != root2.data) {
            return false;
        }
        boolean currentNodeCheck = false;
        if(root1.data==root2.data){
            currentNodeCheck = true ;
        }

        // L: Check left subtrees
        boolean left = isIdentical(root1.left, root2.left);

        // R: Check right subtrees
        boolean right = isIdentical(root1.right, root2.right);

        // Combine all three conditions
        return left && right && currentNodeCheck;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create first Binary Tree
        System.out.println("Create First Binary Tree:");
        TreeNode root1 = createTree(sc);

        // Create second Binary Tree
        System.out.println("\nCreate Second Binary Tree:");
        TreeNode root2 = createTree(sc);

        // Check whether both trees are identical
        boolean result = isIdentical(root1, root2);

        if (result) {
            System.out.println("\nBoth Binary Trees are Identical.");
        } else {
            System.out.println("\nBoth Binary Trees are NOT Identical.");
        }

        sc.close();
    }
}
