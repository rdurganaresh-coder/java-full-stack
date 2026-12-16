package leetcode.trees.lc_0700_search_in_a_binary_search_tree.java;

// Problem: Search in a Binary Search Tree
// Approach 1/2: 2 approach with great explanation. Beats 84% user.  Recursive and Looping
// Source: https://leetcode.com/problems/search-in-a-binary-search-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #700 - Search in a Binary Search Tree (Easy)
 *
 * You are given the root of a binary search tree (BST) and an integer val.
 *
 * Find the node in the BST that the node's value equals val and return the subtree rooted with that node.
 * If such a node does not exist, return null.
 *
 * Example 1:
 *
 * Input: root = [4,2,7,1,3], val = 2
 * Output: [2,1,3]
 *
 * Example 2:
 *
 * Input: root = [4,2,7,1,3], val = 5
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 5000].
 *
 * - 1 <= Node.val <= 10^7
 *
 * - root is a binary search tree.
 *
 * - 1 <= val <= 10^7
 */
public class Solution0700_SearchInABinarySearchTree_Approach1 {
public:
    TreeNode* searchBST(TreeNode* root, int target) {

        // If the root is null (i.e., the tree is empty) or we have reached a leaf node,
        // we cannot find the target in the tree, so we return null.
        if (root == NULL) return NULL;

        // If the current node's value is equal to the target value,
        // then we have found the node containing the target value, so we return this node.
        if (root->val == target) return root;

        // If the target value is lesser than the current node's value,
        // we need to search in the left subtree of the current node.
        // So we recursively call the searchBST function with the left child of the current node.
        else if(root->val > target) return searchBST(root->left,target);

        // If the target value is greater than the current node's value,
        // we need to search in the right subtree of the current node.
        // So we recursively call the searchBST function with the right child of the current node.
        else return searchBST(root->right, target);

        
    }
};
