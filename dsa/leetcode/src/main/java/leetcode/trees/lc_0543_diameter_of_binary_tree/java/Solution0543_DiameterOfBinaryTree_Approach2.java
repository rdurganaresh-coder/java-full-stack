package leetcode.trees.lc_0543_diameter_of_binary_tree.java;

// Problem: Diameter of Binary Tree
// Approach 2/3: ✔️✔️Beat 100% |  Simple Explanation | C++/Java/Python | TC-O(N)
// Source: https://leetcode.com/problems/diameter-of-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #543 - Diameter of Binary Tree (Easy)
 *
 * Given the root of a binary tree, return the length of the diameter of the tree.
 *
 * The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This
 * path may or may not pass through the root.
 *
 * The length of a path between two nodes is represented by the number of edges between them.
 *
 * Example 1:
 *
 * Input: root = [1,2,3,4,5]
 * Output: 3
 * Explanation: 3 is the length of the path [4,2,1,3] or [5,2,1,3].
 *
 * Example 2:
 *
 * Input: root = [1,2]
 * Output: 1
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 *
 * - -100 <= Node.val <= 100
 */
public class Solution0543_DiameterOfBinaryTree_Approach2 {
    int help(TreeNode* root, int& diameter) {
        if (root == NULL) return 0;                         // Base case: NULL node has height 0
        int left = help(root->left, diameter);             // Height of left subtree
        int right = help(root->right, diameter);          // Height of right subtree
        diameter = max(diameter, left + right);          // Update diameter
        return max(left, right) + 1;                    // Return current subtree height
    }

public:
    int diameterOfBinaryTree(TreeNode* root) {
        int diameter = 0;                            // Initialize diameter to 0
        help(root, diameter);                       // Call helper function
        return diameter;                           // Return final diameter
    }
};
