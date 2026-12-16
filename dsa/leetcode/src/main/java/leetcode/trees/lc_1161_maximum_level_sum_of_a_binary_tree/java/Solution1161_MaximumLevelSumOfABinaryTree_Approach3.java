package leetcode.trees.lc_1161_maximum_level_sum_of_a_binary_tree.java;

// Problem: Maximum Level Sum of a Binary Tree
// Approach 3/3: ⚡O(n) Solution Using BFS to Get Maximum Level Sum [Python, C, C++, Java, Javascript]
// Source: https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1161 - Maximum Level Sum of a Binary Tree (Medium)
 *
 * Given the root of a binary tree, the level of its root is 1, the level of its children is 2, and so on.
 *
 * Return the smallest level x such that the sum of all the values of nodes at level x is maximal.
 *
 * Example 1:
 *
 * Input: root = [1,7,0,7,-8,null,null]
 * Output: 2
 * Explanation:
 * Level 1 sum = 1.
 * Level 2 sum = 7 + 0 = 7.
 * Level 3 sum = 7 + -8 = -1.
 * So we return the level with the maximum sum which is level 2.
 *
 * Example 2:
 *
 * Input: root = [989,null,10250,98693,-89388,null,null,null,-32127]
 * Output: 2
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 *
 * - -10^5 <= Node.val <= 10^5
 */
public class Solution1161_MaximumLevelSumOfABinaryTree_Approach3 {
    public int maxLevelSum(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int level = 1;
        int maxLevel = 1;
        int maxSum = Integer.MIN_VALUE;

        while (!queue.isEmpty()) {
            int size = queue.size();
            int levelSum = 0;

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                levelSum += node.val;

                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);
            }

            if (levelSum > maxSum) {
                maxSum = levelSum;
                maxLevel = level;
            }

            level++;
        }

        return maxLevel;
    }
}
