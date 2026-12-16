package leetcode.trees.lc_1339_maximum_product_of_splitted_binary_tree.java;

// Problem: Maximum Product of Splitted Binary Tree
// Approach 2/3: Brute Force → Optimal | Postorder DFS 100% | · C++  Java · Python | Interview Insights
// Source: https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1339 - Maximum Product of Splitted Binary Tree (Medium)
 *
 * Given the root of a binary tree, split the binary tree into two subtrees by removing one edge such that
 * the product of the sums of the subtrees is maximized.
 *
 * Return the maximum product of the sums of the two subtrees. Since the answer may be too large, return it
 * modulo 10^9 + 7.
 *
 * Note that you need to maximize the answer before taking the mod and not after taking it.
 *
 * Example 1:
 *
 * Input: root = [1,2,3,4,5,6]
 * Output: 110
 * Explanation: Remove the red edge and get 2 binary trees with sum 11 and 10. Their product is 110 (11*10)
 *
 * Example 2:
 *
 * Input: root = [1,null,2,3,4,null,null,5,6]
 * Output: 90
 * Explanation: Remove the red edge and get 2 binary trees with sum 15 and 6.Their product is 90 (15*6)
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [2, 5 * 10^4].
 *
 * - 1 <= Node.val <= 10^4
 */
public class Solution1339_MaximumProductOfSplittedBinaryTree_Approach2 {
    static final int MOD = 1_000_000_007;
    long maxProduct = 0;

    // Computes total sum of the entire tree
    long totalSum(TreeNode root) {
        if (root == null) return 0;
        return root.val 
             + totalSum(root.left) 
             + totalSum(root.right);
    }

    // Computes sum of subtree rooted at given node
    long subtreeSum(TreeNode root) {
        if (root == null) return 0;
        return root.val 
             + subtreeSum(root.left) 
             + subtreeSum(root.right);
    }

    // DFS to try cutting above every node
    void dfs(TreeNode node, TreeNode root, long total) {
        if (node == null) return;

        // We cannot cut above the root
        if (node != root) {
            long sub = subtreeSum(node);   // O(n) call
            long product = sub * (total - sub);
            maxProduct = Math.max(maxProduct, product);
        }

        dfs(node.left, root, total);
        dfs(node.right, root, total);
    }

    public int maxProduct(TreeNode root) {
        long total = totalSum(root);  // O(n)
        dfs(root, root, total);       // O(n²)
        return (int)(maxProduct % MOD);
    }
}
