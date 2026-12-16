package leetcode.trees.lc_0102_binary_tree_level_order_traversal.java;

// Problem: Binary Tree Level Order Traversal
// Approach 1/2: beats 100% || two solutions DFS and BFS  || simply explained
// Source: https://leetcode.com/problems/binary-tree-level-order-traversal/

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

//Approach 1 - Level Order Traversal using Queue , standart BFS
/**
 * [PROBLEM STATEMENT]
 * #102 - Binary Tree Level Order Traversal (Medium)
 *
 * Given the root of a binary tree, return the level order traversal of its nodes' values. (i.e., from left
 * to right, level by level).
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: [[3],[9,20],[15,7]]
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
public class Solution0102_BinaryTreeLevelOrderTraversal_Approach1 {
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if (root == null) return ans;
        q.offer(root);
        while (!q.isEmpty()){
            List<Integer> row = new ArrayList<>();
            int n = q.size();
            for (int i =0; i< n ; i++){
                TreeNode front = q.poll();
                row.add(front.val);
                if (front.left != null) q.offer(front.left);
                if (front.right != null) q.offer(front.right);
            }
            ans.add(row);
        }
        return ans;
    }
}

//Approach 2 - Level Order Traversal using DFS (recursion)
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(root, 0, ans);
        return ans;
    }

    void helper(TreeNode root, int level, List<List<Integer>> ans){
        if (root == null) return;
        //add new array if not present
        if (level == ans.size()){
            ans.add(new ArrayList<>());
        }
        //add curr val
        ans.get(level).add(root.val);

        helper(root.left, level + 1 , ans);
        helper(root.right, level+1 , ans);

    }
    
}
