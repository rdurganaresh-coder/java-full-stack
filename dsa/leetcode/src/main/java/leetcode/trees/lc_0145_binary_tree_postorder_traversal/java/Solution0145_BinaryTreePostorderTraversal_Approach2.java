package leetcode.trees.lc_0145_binary_tree_postorder_traversal.java;

// Problem: Binary Tree Postorder Traversal
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/binary-tree-postorder-traversal/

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
 * #145 - Binary Tree Postorder Traversal (Easy)
 *
 * Given the root of a binary tree, return the postorder traversal of its nodes' values.
 *
 * Example 1:
 *
 * Input: root = [1,null,2,3]
 *
 * Output: [3,2,1]
 *
 * Explanation:
 *
 * Example 2:
 *
 * Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
 *
 * Output: [4,6,7,5,2,9,8,3,1]
 *
 * Explanation:
 *
 * Example 3:
 *
 * Input: root = []
 *
 * Output: []
 *
 * Example 4:
 *
 * Input: root = [1]
 *
 * Output: [1]
 *
 * Constraints:
 *
 * - The number of the nodes in the tree is in the range [0, 100].
 *
 * - -100 <= Node.val <= 100
 *
 * Follow up: Recursive solution is trivial, could you do it iteratively?
 */
public class Solution0145_BinaryTreePostorderTraversal_Approach2 {

    public List<Integer> postorderTraversal(TreeNode root) {
        // List to store the result of postorder traversal
        List<Integer> result = new ArrayList<>();
        // Stack to facilitate the traversal of nodes
        Deque<TreeNode> traversalStack = new ArrayDeque<>();
        TreeNode currentNode = root;

        // Traverse the tree while there are nodes to process
        while (currentNode != null || !traversalStack.isEmpty()) {
            if (currentNode != null) {
                // Add current node's value to result list before going to its children
                result.add(currentNode.val);
                // Push current node onto the stack
                traversalStack.push(currentNode);
                // Move to the right child
                currentNode = currentNode.right;
            } else {
                // Pop the node from the stack and move to its left child
                currentNode = traversalStack.pop();
                currentNode = currentNode.left;
            }
        }
        // Reverse the result list to get the correct postorder sequence
        Collections.reverse(result);
        return result;
    }
}
