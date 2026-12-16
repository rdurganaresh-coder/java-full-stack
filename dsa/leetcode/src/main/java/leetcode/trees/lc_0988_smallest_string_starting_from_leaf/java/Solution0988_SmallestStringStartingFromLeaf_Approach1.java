package leetcode.trees.lc_0988_smallest_string_starting_from_leaf.java;

// Problem: Smallest String Starting From Leaf
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/smallest-string-starting-from-leaf/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #988 - Smallest String Starting From Leaf (Medium)
 *
 * You are given the root of a binary tree where each node has a value in the range [0, 25] representing the
 * letters 'a' to 'z'.
 *
 * Return the lexicographically smallest string that starts at a leaf of this tree and ends at the root.
 *
 * As a reminder, any shorter prefix of a string is lexicographically smaller.
 *
 * - For example, "ab" is lexicographically smaller than "aba".
 *
 * A leaf of a node is a node that has no children.
 *
 * Example 1:
 *
 * Input: root = [0,1,2,3,4,3,4]
 * Output: "dba"
 *
 * Example 2:
 *
 * Input: root = [25,1,3,1,3,0,2]
 * Output: "adz"
 *
 * Example 3:
 *
 * Input: root = [2,2,1,null,1,0,null,0]
 * Output: "abc"
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 8500].
 *
 * - 0 <= Node.val <= 25
 */
public class Solution0988_SmallestStringStartingFromLeaf_Approach1 {
    String smallestString = "";

    public String smallestFromLeaf(TreeNode root) {
        dfs(root, "");
        return smallestString;
    }

    // Helper function to find the lexicographically smallest string
    void dfs(TreeNode root, String currentString) {

        // If the current node is NULL, return
        if (root == null) {
            return;
        }

        // Construct the current string by appending 
        // the character corresponding to the node's value
        currentString = (char) (root.val + 'a') + currentString;

        // If the current node is a leaf node
        if (root.left == null && root.right == null) {

            // If the current string is smaller than the result 
            // or if the result is empty
            if (smallestString.isEmpty() || smallestString.compareTo(currentString) > 0) {
                smallestString = currentString;
            }
        }

        // Recursively traverse the left subtree
        if (root.left != null) {
            dfs(root.left, currentString);
        } 

        // Recursively traverse the right subtree
        if (root.right != null) {
            dfs(root.right, currentString);
        }

    }
}
