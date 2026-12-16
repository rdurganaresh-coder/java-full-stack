package leetcode.trees.lc_0637_average_of_levels_in_binary_tree.java;

// Problem: Average of Levels in Binary Tree
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/average-of-levels-in-binary-tree/

import java.util.*;

//Apply Breadth first search.
//Asked in Amazon and Meta
/**
 * [PROBLEM STATEMENT]
 * #637 - Average of Levels in Binary Tree (Easy)
 *
 * Given the root of a binary tree, return the average value of the nodes on each level in the form of an
 * array. Answers within 10^-5 of the actual answer will be accepted.
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: [3.00000,14.50000,11.00000]
 * Explanation: The average value of nodes on level 0 is 3, on level 1 is 14.5, and on level 2 is 11.
 * Hence return [3, 14.5, 11].
 *
 * Example 2:
 *
 * Input: root = [3,9,20,15,7]
 * Output: [3.00000,14.50000,11.00000]
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 *
 * - -2^31 <= Node.val <= 2^31 - 1
 */
public class Solution0637_AverageOfLevelsInBinaryTree_Approach3 {

    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList();
        q.offer(root);
        while (!q.isEmpty()) {
            int queue_size = q.size();
            double avg = 0;
            for (int i = 0; i < queue_size; i++) {
                TreeNode cur = q.poll();
                avg += cur.val;
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
            ans.add(avg / queue_size);
        }
        return ans;
    }
}
