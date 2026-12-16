package leetcode.trees.lc_0993_cousins_in_binary_tree.java;

// Problem: Cousins in Binary Tree
// Approach 2/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏
// Source: https://leetcode.com/problems/cousins-in-binary-tree/

import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

/**
 * [PROBLEM STATEMENT]
 * #993 - Cousins in Binary Tree (Easy)
 *
 * Given the root of a binary tree with unique values and the values of two different nodes of the tree x
 * and y, return true if the nodes corresponding to the values x and y in the tree are cousins, or false
 * otherwise.
 *
 * Two nodes of a binary tree are cousins if they have the same depth with different parents.
 *
 * Note that in a binary tree, the root node is at the depth 0, and children of each depth k node are at the
 * depth k + 1.
 *
 * Example 1:
 *
 * Input: root = [1,2,3,4], x = 4, y = 3
 * Output: false
 *
 * Example 2:
 *
 * Input: root = [1,2,3,null,4,null,5], x = 5, y = 4
 * Output: true
 *
 * Example 3:
 *
 * Input: root = [1,2,3,null,4], x = 2, y = 3
 * Output: false
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [2, 100].
 *
 * - 1 <= Node.val <= 100
 *
 * - Each node has a unique value.
 *
 * - x != y
 *
 * - x and y are exist in the tree.
 */
public class Solution0993_CousinsInBinaryTree_Approach2 {
    public boolean isCousins(TreeNode root, int x, int y) {
        if (root == null) return false;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean foundX = false, foundY = false;

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();

                // Check if x and y are siblings
                if (current.left != null && current.right != null) {
                    if ((current.left.val == x && current.right.val == y) ||
                        (current.left.val == y && current.right.val == x)) {
                        return false;
                    }
                }

                // Check for x and y at the current level
                if (current.left != null) {
                    queue.add(current.left);
                    if (current.left.val == x) foundX = true;
                    if (current.left.val == y) foundY = true;
                }

                if (current.right != null) {
                    queue.add(current.right);
                    if (current.right.val == x) foundX = true;
                    if (current.right.val == y) foundY = true;
                }
            }

            // If both are found at the same level and not siblings, they are cousins
            if (foundX && foundY) return true;

            // If one is found but not the other, they are not cousins
            if (foundX || foundY) return false;
        }

        return false;
    }
}
