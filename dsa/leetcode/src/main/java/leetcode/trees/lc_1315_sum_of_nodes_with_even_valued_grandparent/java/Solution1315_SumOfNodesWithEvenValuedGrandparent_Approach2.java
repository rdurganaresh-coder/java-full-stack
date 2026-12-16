package leetcode.trees.lc_1315_sum_of_nodes_with_even_valued_grandparent.java;

// Problem: Sum of Nodes with Even-Valued Grandparent
// Approach 2/2: Official Editorial #2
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
public class Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach2 {
    int findVal(TreeNode root) {
        return root == null ? 0 : root.val;
    }
    
    public int sumEvenGrandparent(TreeNode root) {
        if (root == null) {
            return 0;
        }
        
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        
        int sum = 0;
        while (!q.isEmpty()) {
            TreeNode curr = q.remove();
            
            // If the node value is even, then Check the four grandchildren
            // And add the value.
            if (curr.val % 2 == 0) {
                if (curr.left != null) {
                    sum += findVal(curr.left.left) + findVal(curr.left.right);
                }
                if (curr.right != null) {
                    sum += findVal(curr.right.left) + findVal(curr.right.right);
                }
            }
            
            // Add the non-null child of the current node.
            if (curr.left != null) 
                q.add(curr.left);
            if (curr.right != null)
                q.add(curr.right);
        }
        
        return sum;
    }
}
