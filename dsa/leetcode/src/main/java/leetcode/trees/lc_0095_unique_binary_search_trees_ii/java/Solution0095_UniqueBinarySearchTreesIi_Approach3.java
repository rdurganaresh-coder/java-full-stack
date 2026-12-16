package leetcode.trees.lc_0095_unique_binary_search_trees_ii.java;

// Problem: Unique Binary Search Trees II
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/unique-binary-search-trees-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #95 - Unique Binary Search Trees II (Medium)
 *
 * Given an integer n, return all the structurally unique BST's (binary search trees), which has exactly n
 * nodes of unique values from 1 to n. Return the answer in any order.
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: [[1,null,2,null,3],[1,null,3,2],[2,1,3],[3,1,null,null,2],[3,2,null,1]]
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: [[1]]
 *
 * Constraints:
 *
 * - 1 <= n <= 8
 */
public class Solution0095_UniqueBinarySearchTreesIi_Approach3 {
    public List<TreeNode> generateTrees(int n) {
        List<List<TreeNode>> dp = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            dp.add(new ArrayList<>());
        }
        dp.get(0).add(null);

        for (int numberOfNodes = 1; numberOfNodes <= n; numberOfNodes++) {
            for (int i = 1; i <= numberOfNodes; i++) {
                int j = numberOfNodes - i;
                for (TreeNode left : dp.get(i - 1)) {
                    for (TreeNode right : dp.get(j)) {
                        TreeNode root = new TreeNode(i, left, clone(right, i));
                        dp.get(numberOfNodes).add(root);
                    }
                }
            }
        }
        return dp.get(n);
    }

    private TreeNode clone(TreeNode node, int offset) {
        if (node == null) {
            return null;
        }
        TreeNode clonedNode = new TreeNode(node.val + offset);
        clonedNode.left = clone(node.left, offset);
        clonedNode.right = clone(node.right, offset);
        return clonedNode;
    }
}
