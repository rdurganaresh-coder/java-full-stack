package leetcode.trees.lc_0111_minimum_depth_of_binary_tree.java;

// Problem: Minimum Depth of Binary Tree
// Approach 1/1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
// Source: https://leetcode.com/problems/minimum-depth-of-binary-tree/

import java.util.*;
/**
 * [PROBLEM STATEMENT]
 * #111 - Minimum Depth of Binary Tree (Easy)
 *
 * Given a binary tree, find its minimum depth.
 *
 * The minimum depth is the number of nodes along the shortest path from the root node down to the nearest
 * leaf node.
 *
 * Note: A leaf is a node with no children.
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: 2
 *
 * Example 2:
 *
 * Input: root = [2,null,3,null,4,null,5,null,6]
 * Output: 5
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 10^5].
 *
 * - -1000 <= Node.val <= 1000
 */
public class Solution0111_MinimumDepthOfBinaryTree {
    public int minDepth(TreeNode root) {
        if (root == null) return 0;  // If the tree is empty, return depth 0

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int depth = 1;  // Start with depth 1 as we are at the root
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                
                // If it's a leaf node, return the current depth
                if (node.left == null && node.right == null) {
                    return depth;
                }
                
                // Add left and right children to the queue, if they exist
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            depth++;
        }
        
        return 0;  // This line will never be reached if the tree is valid
    }
}
