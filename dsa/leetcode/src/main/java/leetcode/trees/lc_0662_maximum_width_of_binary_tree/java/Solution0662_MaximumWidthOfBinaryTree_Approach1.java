package leetcode.trees.lc_0662_maximum_width_of_binary_tree.java;

// Problem: Maximum Width of Binary Tree
// Approach 1/2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
// Source: https://leetcode.com/problems/maximum-width-of-binary-tree/

import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x) { val = x; }
}

/**
 * [PROBLEM STATEMENT]
 * #662 - Maximum Width of Binary Tree (Medium)
 *
 * Given the root of a binary tree, return the maximum width of the given tree.
 *
 * The maximum width of a tree is the maximum width among all levels.
 *
 * The width of one level is defined as the length between the end-nodes (the leftmost and rightmost non-
 * null nodes), where the null nodes between the end-nodes that would be present in a complete binary tree
 * extending down to that level are also counted into the length calculation.
 *
 * It is guaranteed that the answer will in the range of a 32-bit signed integer.
 *
 * Example 1:
 *
 * Input: root = [1,3,2,5,3,null,9]
 * Output: 4
 * Explanation: The maximum width exists in the third level with length 4 (5,3,null,9).
 *
 * Example 2:
 *
 * Input: root = [1,3,2,5,null,null,9,6,null,7]
 * Output: 7
 * Explanation: The maximum width exists in the fourth level with length 7 (6,null,null,null,null,null,7).
 *
 * Example 3:
 *
 * Input: root = [1,3,2,5]
 * Output: 2
 * Explanation: The maximum width exists in the second level with length 2 (3,2).
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 3000].
 *
 * - -100 <= Node.val <= 100
 */
public class Solution0662_MaximumWidthOfBinaryTree_Approach1 {
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;

        Queue<Pair<TreeNode, Integer>> queue = new LinkedList<>();
        queue.offer(new Pair<>(root, 0));
        int maxWidth = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            int levelStart = queue.peek().getValue();
            int levelEnd = 0;

            for (int i = 0; i < levelSize; i++) {
                Pair<TreeNode, Integer> entry = queue.poll();
                TreeNode node = entry.getKey();
                int position = entry.getValue();
                levelEnd = position;

                if (node.left != null) queue.offer(new Pair<>(node.left, position * 2));
                if (node.right != null) queue.offer(new Pair<>(node.right, position * 2 + 1));
            }

            maxWidth = Math.max(maxWidth, levelEnd - levelStart + 1);
        }

        return maxWidth;
    }
}
