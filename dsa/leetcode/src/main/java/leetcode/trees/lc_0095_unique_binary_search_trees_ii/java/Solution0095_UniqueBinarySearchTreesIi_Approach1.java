package leetcode.trees.lc_0095_unique_binary_search_trees_ii.java;

// Problem: Unique Binary Search Trees II
// Approach 1/3: Official Editorial #1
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
public class Solution0095_UniqueBinarySearchTreesIi_Approach1 {
    public List<TreeNode> allPossibleBST(
        int start,
        int end,
        Map<Pair<Integer, Integer>, List<TreeNode>> memo
    ) {
        List<TreeNode> res = new ArrayList<>();
        if (start > end) {
            res.add(null);
            return res;
        }
        if (memo.containsKey(new Pair<>(start, end))) {
            return memo.get(new Pair<>(start, end));
        }
        // Iterate through all values from start to end to construct left and right subtree recursively.
        for (int i = start; i <= end; ++i) {
            List<TreeNode> leftSubTrees = allPossibleBST(start, i - 1, memo);
            List<TreeNode> rightSubTrees = allPossibleBST(i + 1, end, memo);

            // Loop through all left and right subtrees and connect them to ith root.
            for (TreeNode left : leftSubTrees) {
                for (TreeNode right : rightSubTrees) {
                    TreeNode root = new TreeNode(i, left, right);
                    res.add(root);
                }
            }
        }
        memo.put(new Pair<>(start, end), res);
        return res;
    }

    public List<TreeNode> generateTrees(int n) {
        Map<Pair<Integer, Integer>, List<TreeNode>> memo = new HashMap<>();
        return allPossibleBST(1, n, memo);
    }
}
