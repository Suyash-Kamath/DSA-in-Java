// Balanced Binary Tree means whose absolute value (LST Height - RST Height) <=1, this is for each and every Node
// In case of height , consider the root node as 1 , the height is always 1 for the root node

// ek node pe condition chec , baaki recursion sambhaal legaa for rst and lst , and at last club all answers , of lst , root and rst

// This is not optimal code , as it is O(N square)

/*

Height nikaalni pad rahi kyu ki upar se neeche aa raha hu , if neeche to upar , then dikkat nahi and 
optimised code likh sakte the 

NLR se solve kar rahe hai humm, uski vajase pehele root fir left and right subtree ki height nikaalni padti hai 

what if I solve by LRN ? bottom up build karoge answer, lrn SE HEIGHT NAHI NIKAALNI PADI MUJHE KAHIPE BHI 

 */
/*
import java.util.*;

public class TreeBalancedOrNot {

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

    // Method to check whether a Binary Tree is balanced or not
    public static boolean isBalanced(TreeNode root) {

        // Base case: An empty tree is balanced
        if (root == null) {
            return true;
        }
        
        // leaf node by default 0 hai 
        if(root.left==null && root.right ==null) {
            
            return true;
            
            }

        // Calculate the height of left subtree
        int leftHeight = height(root.left);

        // Calculate the height of right subtree
        int rightHeight = height(root.right);
        
        int diff = Math.abs(leftHeight-rightHeight);
        boolean currentNodeCheck = false;

        if(diff<=1){
            currentNodeCheck = true ;
        }
        // baaki rec , sambhaal lega
        
        

        // Check whether left subtree is balanced
        boolean left = isBalanced(root.left);

        // Check whether right subtree is balanced
        boolean right = isBalanced(root.right);

        // Return the combined result
        return left && right && currentNodeCheck;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Start constructing the Binary Tree
        TreeNode root = createTree(sc);

        // Check whether the Binary Tree is balanced
        boolean result = isBalanced(root);

        if (result) {
            System.out.println("\nBinary Tree is Balanced.");
        } else {
            System.out.println("\nBinary Tree is Not Balanced.");
        }

        sc.close();
    }
}
*/

/*

import java.util.*;

public class TreeBalancedOrNot {

    // TreeNode class represents an individual node in a Binary Tree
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

        System.out.print("Enter the data (-1 for NULL): ");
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

    // Optimised method to check whether a Binary Tree is balanced
    public static int checkBalanced(TreeNode root) {

        // Base case: Empty tree has height 0
        if (root == null) {
            return 0;
        }

        // L: Calculate left subtree height
        int leftHeight = checkBalanced(root.left);

        // If left subtree is unbalanced, propagate -1
        if (leftHeight == -1) {
            return -1;
        }

        // R: Calculate right subtree height
        int rightHeight = checkBalanced(root.right);

        // If right subtree is unbalanced, propagate -1
        if (rightHeight == -1) {
            return -1;
        }

        // N: Check current node's balance condition
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        // Return height of current subtree
        return 1 + Math.max(leftHeight, rightHeight);
    }

    // Wrapper method
    public static boolean isBalanced(TreeNode root) {
        return checkBalanced(root) != -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeNode root = createTree(sc);

        boolean result = isBalanced(root);

        if (result) {
            System.out.println("\nBinary Tree is Balanced.");
        } else {
            System.out.println("\nBinary Tree is Not Balanced.");
        }

        sc.close();
    }
}

*/


import java.util.*;

public class TreeBalancedOrNot {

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

    // Pair class to return both height and balanced status
    static class Pair {
        int height;
        boolean isBalanced;

        Pair(int height, boolean isBalanced) {
            this.height = height;
            this.isBalanced = isBalanced;
        }
    }

    // Create Binary Tree
    public static TreeNode createTree(Scanner sc) {

        System.out.print("Enter the data (-1 for NULL): ");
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

    // Postorder: Left -> Right -> Node
    public static Pair checkBalanced(TreeNode root) {

        // Base case
        if (root == null) {
            return new Pair(0, true);
        }
        
        if(root.left==null && root.right==null){
            return new Pair(1,true);
        }

        // L: Left subtree
        Pair left = checkBalanced(root.left);

        // R: Right subtree
        Pair right = checkBalanced(root.right);

        // N: Current node

        int height = 1 + Math.max(left.height, right.height);

        boolean currentNodeBalanced =
                Math.abs(left.height - right.height) <= 1;

        boolean isBalanced =
                left.isBalanced &&
                right.isBalanced &&
                currentNodeBalanced;

        return new Pair(height, isBalanced);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeNode root = createTree(sc);

        Pair result = checkBalanced(root);

        System.out.println("\nHeight: " + result.height);

        if (result.isBalanced) {
            System.out.println("Binary Tree is Balanced.");
        } else {
            System.out.println("Binary Tree is Not Balanced.");
        }

        sc.close();
    }
}

// This is solved in O(N) Time Complexity