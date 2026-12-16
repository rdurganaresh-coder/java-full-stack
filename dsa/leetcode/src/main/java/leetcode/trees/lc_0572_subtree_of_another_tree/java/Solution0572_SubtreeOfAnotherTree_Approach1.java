package leetcode.trees.lc_0572_subtree_of_another_tree.java;

// Problem: Subtree of Another Tree
// Approach 1/2: [Animated Video] Easy O(N+M) Serialized Optimal Solution VISUALIZED
// Source: https://leetcode.com/problems/subtree-of-another-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #572 - Subtree of Another Tree (Easy)
 *
 * Given the roots of two binary trees root and subRoot, return true if there is a subtree of root with the
 * same structure and node values of subRoot and false otherwise.
 *
 * A subtree of a binary tree tree is a tree that consists of a node in tree and all of this node's
 * descendants. The tree tree could also be considered as a subtree of itself.
 *
 * Example 1:
 *
 * Input: root = [3,4,5,1,2], subRoot = [4,1,2]
 * Output: true
 *
 * Example 2:
 *
 * Input: root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]
 * Output: false
 *
 * Constraints:
 *
 * - The number of nodes in the root tree is in the range [1, 2000].
 *
 * - The number of nodes in the subRoot tree is in the range [1, 1000].
 *
 * - -10^4 <= root.val <= 10^4
 *
 * - -10^4 <= subRoot.val <= 10^4
 */
public class Solution0572_SubtreeOfAnotherTree_Approach1 {
    private boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    private boolean helper(TreeNode p, TreeNode q) {
        if (p == null) {
            return false;
        }
        if (isSameTree(p, q)) {
            return true;
        }
        return helper(p.left, q) || helper(p.right, q);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return helper(root, subRoot);
    }
}
