package leetcode.trees.lc_0107_binary_tree_level_order_traversal_ii.java;

// Problem: Binary Tree Level Order Traversal II
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/binary-tree-level-order-traversal-ii/

import java.util.*;

//Same just reverse in the end.
//Reversing in the end is better than using add(0, E) in case of arraylist as it's an O(1) operation.

/**
 * [PROBLEM STATEMENT]
 * #107 - Binary Tree Level Order Traversal II (Medium)
 *
 * Given the root of a binary tree, return the bottom-up level order traversal of its nodes' values. (i.e.,
 * from left to right, level by level from leaf to root).
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: [[15,7],[9,20],[3]]
 *
 * Example 2:
 *
 * Input: root = [1]
 * Output: [[1]]
 *
 * Example 3:
 *
 * Input: root = []
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 2000].
 *
 * - -1000 <= Node.val <= 1000
 */
public class Solution0107_BinaryTreeLevelOrderTraversalIi_Approach2 {

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode cur = q.poll();
                level.add(cur.val);
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
            ans.add(level);
        }
        int i = 0, j = ans.size() - 1;
        //reverse the list
        Collections.reverse(ans);
        return ans;
    }
}
