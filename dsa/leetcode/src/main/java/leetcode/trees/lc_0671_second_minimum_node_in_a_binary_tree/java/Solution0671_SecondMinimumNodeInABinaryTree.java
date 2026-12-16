package leetcode.trees.lc_0671_second_minimum_node_in_a_binary_tree.java;

// Problem: Second Minimum Node In a Binary Tree
// Approach 1/1: 🌟🪄 The Easiest Beginner-Friendly Guide to Finding the Second Minimum in a Binary Tree 🌳💡
// Source: https://leetcode.com/problems/second-minimum-node-in-a-binary-tree/

import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

/**
 * [PROBLEM STATEMENT]
 * #671 - Second Minimum Node In a Binary Tree (Easy)
 *
 * Given a non-empty special binary tree consisting of nodes with the non-negative value, where each node in
 * this tree has exactly two or zero sub-node. If the node has two sub-nodes, then this node's value is the
 * smaller value among its two sub-nodes. More formally, the property root.val = min(root.left.val,
 * root.right.val) always holds.
 *
 * Given such a binary tree, you need to output the second minimum value in the set made of all the nodes'
 * value in the whole tree.
 *
 * If no such second minimum value exists, output -1 instead.
 *
 * Example 1:
 *
 * Input: root = [2,2,5,null,null,5,7]
 * Output: 5
 * Explanation: The smallest value is 2, the second smallest value is 5.
 *
 * Example 2:
 *
 * Input: root = [2,2,2]
 * Output: -1
 * Explanation: The smallest value is 2, but there isn't any second smallest value.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 25].
 *
 * - 1 <= Node.val <= 2^31 - 1
 *
 * - root.val == min(root.left.val, root.right.val) for each internal node of the tree.
 */
public class Solution0671_SecondMinimumNodeInABinaryTree {
    public int findSecondMinimumValue(TreeNode root) {
        if (root.left == null) return -1;

        Queue<TreeNode> nodesQueue = new LinkedList<>();
        nodesQueue.add(root);
        int secondMin = Integer.MAX_VALUE;
        int minVal = root.val;
        boolean found = false;

        while (!nodesQueue.isEmpty()) {
            TreeNode currentNode = nodesQueue.poll();

            if (currentNode.left != null) {
                nodesQueue.add(currentNode.left);
                nodesQueue.add(currentNode.right);

                if (currentNode.left.val > minVal) {
                    secondMin = Math.min(secondMin, currentNode.left.val);
                    found = true;
                }

                if (currentNode.right.val > minVal) {
                    secondMin = Math.min(secondMin, currentNode.right.val);
                    found = true;
                }
            }
        }

        return found ? secondMin : -1;
    }
}
