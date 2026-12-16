package leetcode.trees.lc_1028_recover_a_tree_from_preorder_traversal.java;

// Problem: Recover a Tree From Preorder Traversal
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1028 - Recover a Tree From Preorder Traversal (Hard)
 *
 * We run a preorder depth-first search (DFS) on the root of a binary tree.
 *
 * At each node in this traversal, we output D dashes (where D is the depth of this node), then we output
 * the value of this node.  If the depth of a node is D, the depth of its immediate child is D + 1.  The
 * depth of the root node is 0.
 *
 * If a node has only one child, that child is guaranteed to be the left child.
 *
 * Given the output traversal of this traversal, recover the tree and return its root.
 *
 * Example 1:
 *
 * Input: traversal = "1-2--3--4-5--6--7"
 * Output: [1,2,5,3,4,6,7]
 *
 * Example 2:
 *
 * Input: traversal = "1-2--3---4-5--6---7"
 * Output: [1,2,5,3,null,6,null,4,null,7]
 *
 * Example 3:
 *
 * Input: traversal = "1-401--349---90--88"
 * Output: [1,401,null,349,88,90]
 *
 * Constraints:
 *
 * - The number of nodes in the original tree is in the range [1, 1000].
 *
 * - 1 <= Node.val <= 10^9
 */
public class Solution1028_RecoverATreeFromPreorderTraversal_Approach3 {

    public TreeNode recoverFromPreorder(String traversal) {
        // List to track the last node at each depth
        List<TreeNode> levels = new ArrayList<>();
        int index = 0, n = traversal.length();

        while (index < n) {
            // Count depth (number of dashes)
            int depth = 0;
            while (index < n && traversal.charAt(index) == '-') {
                depth++;
                index++;
            }

            // Extract node value
            int value = 0;
            while (index < n && Character.isDigit(traversal.charAt(index))) {
                value = value * 10 + (traversal.charAt(index) - '0');
                index++;
            }

            // Create the new node
            TreeNode node = new TreeNode(value);

            // Adjust levels list to match the current depth
            if (depth < levels.size()) {
                levels.set(depth, node);
            } else {
                levels.add(node);
            }

            // Attach the node to its parent
            if (depth > 0) {
                TreeNode parent = levels.get(depth - 1);
                if (parent.left == null) {
                    parent.left = node;
                } else {
                    parent.right = node;
                }
            }
        }

        // The root node is always at index 0
        return levels.get(0);
    }
}
