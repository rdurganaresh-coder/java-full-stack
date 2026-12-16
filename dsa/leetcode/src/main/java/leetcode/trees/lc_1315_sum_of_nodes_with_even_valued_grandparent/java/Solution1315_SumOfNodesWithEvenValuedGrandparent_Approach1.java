package leetcode.trees.lc_1315_sum_of_nodes_with_even_valued_grandparent.java;

// Problem: Sum of Nodes with Even-Valued Grandparent
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/sum-of-nodes-with-even-valued-grandparent/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1315 - Sum of Nodes with Even-Valued Grandparent (Medium)
 *
 * Given the root of a binary tree, return the sum of values of nodes with an even-valued grandparent. If
 * there are no nodes with an even-valued grandparent, return 0.
 *
 * A grandparent of a node is the parent of its parent if it exists.
 *
 * Example 1:
 *
 * Input: root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]
 * Output: 18
 * Explanation: The red nodes are the nodes with even-value grandparent while the blue nodes are the even-
 * value grandparents.
 *
 * Example 2:
 *
 * Input: root = [1]
 * Output: 0
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 *
 * - 1 <= Node.val <= 100
 */
public class Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach1 {
    int solve(TreeNode root, int parent, int gParent) {
        if (root == null) {
            return 0;
        }
        
        // Iterate over the child with updated values of parent and grandparent.
        return solve(root.left, root.val, parent) 
                + solve(root.right, root.val, parent)
                + (gParent % 2 != 0 ? 0 : root.val);
    }

    public int sumEvenGrandparent(TreeNode root) {
        return solve(root, -1, -1);
    }
}
