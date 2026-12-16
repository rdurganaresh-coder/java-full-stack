package leetcode.trees.lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that.java;

// Problem: Find a Corresponding Node of a Binary Tree in a Clone of That Tree
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1379 - Find a Corresponding Node of a Binary Tree in a Clone of That Tree (Easy)
 *
 * Given two binary trees original and cloned and given a reference to a node target in the original tree.
 *
 * The cloned tree is a copy of the original tree.
 *
 * Return a reference to the same node in the cloned tree.
 *
 * Note that you are not allowed to change any of the two trees or the target node and the answer must be a
 * reference to a node in the cloned tree.
 *
 * Example 1:
 *
 * Input: tree = [7,4,3,null,null,6,19], target = 3
 * Output: 3
 * Explanation: In all examples the original and cloned trees are shown. The target node is a green node
 * from the original tree. The answer is the yellow node from the cloned tree.
 *
 * Example 2:
 *
 * Input: tree = [7], target =  7
 * Output: 7
 *
 * Example 3:
 *
 * Input: tree = [8,null,6,null,5,null,4,null,3,null,2,null,1], target = 4
 * Output: 4
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 *
 * - The values of the nodes of the tree are unique.
 *
 * - target node is a node from the original tree and is not null.
 *
 * Follow up: Could you solve the problem if repeated values on the tree are allowed?
 */
public class Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3 {
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        Deque<TreeNode> queue_o = new ArrayDeque();
        queue_o.offer(original);
        
        Deque<TreeNode> queue_c = new ArrayDeque();
        queue_c.offer(cloned);

        while (!queue_o.isEmpty()) {
            TreeNode node_o = queue_o.poll();
            TreeNode node_c = queue_c.poll();
            
            if (node_o == target) {
                return node_c;   
            }
            
            if (node_o.left != null) {
                queue_o.offer(node_o.left);
                queue_c.offer(node_c.left);
            }
            if (node_o.right != null) {
                queue_o.offer(node_o.right);
                queue_c.offer(node_c.right);
            }
        }
        return null;
    }
}
