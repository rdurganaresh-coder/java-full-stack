package gfg.binary_search_tree.gfg_1754_add_greater_values_every_node_given_bst.java;

// Problem: Add Greater Values Every Node Given Bst
// Source: https://www.geeksforgeeks.org/add-greater-values-every-node-given-bst/

import java.util.*;
// Java program to transform a 
// BST to sum tree
class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

/**
 * Given a Binary Search Tree (BST), the task is to modify it so that all greater and equal values in
 * the given BST are added to every node.
 * Examples:
 * Input:
 * Output:
 * Explanation: The above tree represents the greater sum tree where each node contains the sum of all
 * nodes greater than or equal to that node in original tree.
 * The root node 50  becomes 260 (sum of 50 + 60 + 70 + 80).
 * The left child of 50 becomes 330 (sum of 30 + 40 + 50 + 60 + 70 + 80).
 * The right child of 50 becomes 150 (70 + 80) and so on.
 * Table of Content
 * [Naive Approach] Sum for Each Node - O(n^2) Time and O(n) Space
 * [Expected Approach] Using Single Traversal - O(n) Time and O(h) Space
 */
public class Solution1754_AddGreaterValuesEveryNodeGivenBst_Approach4 {

    static void transformToGreaterSumTree(Node root, int[] sum) {
        if (root == null) {
            return;
        }

        // Traverse the right subtree first (larger values)
        transformToGreaterSumTree(root.right, sum);

        // Update the sum and the current node's value
        sum[0] += root.data;
        root.data = sum[0];

        // Traverse the left subtree (smaller values)
        transformToGreaterSumTree(root.left, sum);
    }

    static Node transformTree(Node root) {
      
          // Initialize the cumulative sum
        int[] sum = {0}; 
        transformToGreaterSumTree(root, sum);
        return root;
    }

    static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
      
        // Representation of input binary tree:
        //           50
        //         /    \
        //        30    70
        //      /  \     / \  
        //     20  40  60  80
        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        root = transformTree(root);
        inorder(root);
    }
}
