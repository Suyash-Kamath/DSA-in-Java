// Two Binary Trees are same if they are structurally identical and nodes have the same value
// this is traversal game


import java.util.*;

public class CheckIfBinaryTreesAreIdentical {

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

    // Create Binary Tree
    public static TreeNode createTree(Scanner sc) {

        System.out.print("Enter data (-1 for NULL): ");
        int value = sc.nextInt();

        if (value == -1) {
            return null;
        }

        TreeNode root = new TreeNode(value);

        System.out.println("Going left of " + root.data);
        root.left = createTree(sc);

        System.out.println("Going right of " + root.data);
        root.right = createTree(sc);

        return root;
    }

    // Check whether two Binary Trees are identical
    public static boolean isIdentical(TreeNode root1, TreeNode root2) {

        // Both trees are empty
        if (root1 == null && root2 == null) {
            return true;
        }

        // Only one tree is empty
        if (root1 == null || root2 == null) {
            return false;
        }

        // Check current node data
        if (root1.data != root2.data) {
            return false;
        }

        // Check left and right subtrees
        boolean left = isIdentical(root1.left, root2.left);

        boolean right = isIdentical(root1.right, root2.right);

        return left && right;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Create First Binary Tree:");
        TreeNode root1 = createTree(sc);

        System.out.println("\nCreate Second Binary Tree:");
        TreeNode root2 = createTree(sc);

        boolean result = isIdentical(root1, root2);

        if (result) {
            System.out.println("\nBoth Binary Trees are Identical.");
        } else {
            System.out.println("\nBoth Binary Trees are NOT Identical.");
        }

        sc.close();
    }
}