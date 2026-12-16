package gfg.binary_search_tree.gfg_1753_a_program_to_check_if_a_binary_tree_is_bst_or_not.java;

// Problem: A Program To Check If A Binary Tree Is Bst Or Not
// Source: https://www.geeksforgeeks.org/a-program-to-check-if-a-binary-tree-is-bst-or-not/

import java.io.*;
import java.util.*;
import java.util.LinkedList;
import java.util.Queue;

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
public class Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1 {
    int data;
    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1 left;
    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1 right;

    Solution1753_AProgramToCheckIfABinaryTreeIsBstOrNot_Approach1(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
