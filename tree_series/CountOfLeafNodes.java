
// import java.util.*;

// public class CountOfLeafNodes {

//     // TreeNode class represents an individual node in a Binary Tree
//     static class TreeNode {

//         int data;
//         TreeNode left;
//         TreeNode right;

//         TreeNode(int value) {
//             this.data = value;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     // Method to create a Binary Tree recursively
//     public static TreeNode createTree(Scanner sc) {

//         System.out.print("Enter the data (-1 for NULL): ");
//         int value = sc.nextInt();

//         if (value == -1) {
//             return null;
//         }

//         TreeNode root = new TreeNode(value);

//         System.out.println("Going to left of " + root.data);
//         root.left = createTree(sc);

//         System.out.println("Going to right of " + root.data);
//         root.right = createTree(sc);

//         return root;
//     }

//     // Count Leaf Nodes using Preorder Traversal
//     public static int countLeafNodes(TreeNode root) {

//         // Base case
//         if (root == null) {
//             return 0;
//         }

//         // Check if current node is a leaf node
//         if (root.left == null && root.right == null) {
//             return 1;
//         }

//         // Traverse left subtree
//         int leftCount = countLeafNodes(root.left);

//         // Traverse right subtree
//         int rightCount = countLeafNodes(root.right);

//         // Return total leaf nodes
//         return leftCount + rightCount;
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         TreeNode root = createTree(sc);

//         int count = countLeafNodes(root);

//         System.out.println("\nTotal Leaf Nodes: " + count);

//         sc.close();
//     }
// }




import java.util.*;

public class CountOfLeafNodes {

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

    // Count Leaf Nodes using Preorder Traversal
    public static int countLeafNodes(TreeNode root) {

        // Base case: If tree is empty, return 0
        if (root == null) {
            return 0;
        }

        // Initialize count
        int count = 0;

        // Check if current node is a leaf node
        if (root.left == null && root.right == null) {
            count++;
        }

        // Count leaf nodes in left subtree
        int left = countLeafNodes(root.left);

        // Count leaf nodes in right subtree
        int right = countLeafNodes(root.right);

        // Return total leaf nodes
        return left + right + count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Start constructing the Binary Tree
        TreeNode root = createTree(sc);

        // Count the leaf nodes
        int count = countLeafNodes(root);

        System.out.println("\nTotal Leaf Nodes: " + count);

        sc.close();
    }
}
