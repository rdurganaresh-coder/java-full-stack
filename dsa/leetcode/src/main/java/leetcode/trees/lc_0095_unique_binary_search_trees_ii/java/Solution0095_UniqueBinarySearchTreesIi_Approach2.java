package leetcode.trees.lc_0095_unique_binary_search_trees_ii.java;

// Problem: Unique Binary Search Trees II
// Approach 2/3: Official Editorial #2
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
public class Solution0095_UniqueBinarySearchTreesIi_Approach2 {
    public List<TreeNode> generateTrees(int n) {
        List<List<List<TreeNode>>> dp = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            List<List<TreeNode>> innerList = new ArrayList<>(n + 1);
            for (int j = 0; j <= n; j++) {
                innerList.add(new ArrayList<>());
            }
            dp.add(innerList);
        }

        for (int i = 1; i <= n; i++) {
            dp.get(i).get(i).add(new TreeNode(i));
        }

        for (int numberOfNodes = 2; numberOfNodes <= n; numberOfNodes++) {
            for (int start = 1; start <= n - numberOfNodes + 1; start++) {
                int end = start + numberOfNodes - 1;
                for (int i = start; i <= end; i++) {
                    List<TreeNode> leftSubtrees = (i != start)
                        ? dp.get(start).get(i - 1)
                        : new ArrayList<>();
                    if (leftSubtrees.isEmpty()) {
                        leftSubtrees.add(null);
                    }
                    List<TreeNode> rightSubtrees = (i != end)
                        ? dp.get(i + 1).get(end)
                        : new ArrayList<>();
                    if (rightSubtrees.isEmpty()) {
                        rightSubtrees.add(null);
                    }

                    for (TreeNode left : leftSubtrees) {
                        for (TreeNode right : rightSubtrees) {
                            TreeNode root = new TreeNode(i, left, right);
                            dp.get(start).get(end).add(root);
                        }
                    }
                }
            }
        }
        return dp.get(1).get(n);
    }
}
