package gfg.binary_search_tree.gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not.java;

// Problem: A Program To Check If A Binary Tree Is Bst Or Not
// Source: https://www.geeksforgeeks.org/a-program-to-check-if-a-binary-tree-is-bst-or-not/

import java.util.*;
// Node structure
class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

/**
 * Given the root of a binary tree, check whether it is a Binary Search Tree (BST) or not. A binary
 * tree is considered a BST if it satisfies the following properties:
 * All nodes in the left subtree of a node have values less than the node's value.
 * All nodes in the right subtree of a node have values greater than the node's value.
 * Both the left and right subtrees are also Binary Search Trees.
 * Return true if the given binary tree is a BST; otherwise, return false.
 * Examples:
 * Input:
 * Output: falseExplanation: In the right subtree of node 10, all values must be greater than 10, but 9
 * < 10. Hence, the tree is not a BST.
 * Output: trueExplanation: Every node satisfies the BST property. Hence, the given binary tree is a
 * valid BST.
 * Table of Content
 * Using Specified range of Min and Max Values - O(n) Time and O(h) Space
 * Using Inorder Traversal - O(n) Time and O(h) Space
 * Using Morris Traversal - O(n) Time and O(1) Space
 */
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach5 {
  
    // Helper function to check if a tree is BST within a given range
    static boolean isBSTUtil(Node node, int min, int max) {
        if (node == null) return true;

        // If the current node's data 
        // is not in the valid range, 
        // return false
        if (node.data < min || node.data > max) return false;

        // Recursively check the left and 
        // right subtrees with updated ranges
        return isBSTUtil(node.left, min, node.data - 1) &&
               isBSTUtil(node.right, node.data + 1, max);
    }
    
    // Function to check if the entire binary tree is a BST
    static boolean isBST(Node root) {
        return isBSTUtil(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public static void main(String[] args) {
      
        // Create a sample binary tree
        //     10
        //    /  \
        //   5    20
        //        / \
        //       9   25
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);
        root.right.left = new Node(9);
        root.right.right = new Node(25);
      
      	if (isBST(root)) {
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}
