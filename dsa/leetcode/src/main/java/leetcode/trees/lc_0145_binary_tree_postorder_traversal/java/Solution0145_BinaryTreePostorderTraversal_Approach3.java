package leetcode.trees.lc_0145_binary_tree_postorder_traversal.java;

// Problem: Binary Tree Postorder Traversal
// Approach 3/3: Official Editorial #3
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
public class Solution0145_BinaryTreePostorderTraversal_Approach3 {

    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        // If the root is null, return an empty list
        if (root == null) {
            return result;
        }

        // Stack to manage the traversal
        Stack<TreeNode> mainStack = new Stack<>();
        // Stack to manage the path
        Stack<TreeNode> pathStack = new Stack<>();

        // Start with the root node
        mainStack.push(root);

        // Process nodes until the main stack is empty
        while (!mainStack.isEmpty()) {
            root = mainStack.peek();

            // If the node is in the path stack and it's the top, add its value
            if (!pathStack.isEmpty() && pathStack.peek() == root) {
                result.add(root.val);
                mainStack.pop();
                pathStack.pop();
            } else {
                // Push the current node to the path stack
                pathStack.push(root);
                // Push right child if it exists
                if (root.right != null) {
                    mainStack.push(root.right);
                }
                // Push left child if it exists
                if (root.left != null) {
                    mainStack.push(root.left);
                }
            }
        }

        return result;
    }
}
