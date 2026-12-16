package leetcode.trees.lc_0968_binary_tree_cameras.java;

// Problem: Binary Tree Cameras
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/binary-tree-cameras/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #968 - Binary Tree Cameras (Hard)
 *
 * You are given the root of a binary tree. We install cameras on the tree nodes where each camera at a node
 * can monitor its parent, itself, and its immediate children.
 *
 * Return the minimum number of cameras needed to monitor all nodes of the tree.
 *
 * Example 1:
 *
 * Input: root = [0,0,null,0,0]
 * Output: 1
 * Explanation: One camera is enough to monitor all nodes if placed as shown.
 *
 * Example 2:
 *
 * Input: root = [0,0,null,0,null,0,null,null,0]
 * Output: 2
 * Explanation: At least two cameras are needed to monitor all nodes of the tree. The above image shows one
 * of the valid configurations of camera placement.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 1000].
 *
 * - Node.val == 0
 */
public class Solution0968_BinaryTreeCameras_Approach2 {
    int ans;
    Set<TreeNode> covered;
    public int minCameraCover(TreeNode root) {
        ans = 0;
        covered = new HashSet();
        covered.add(null);

        dfs(root, null);
        return ans;
    }

    public void dfs(TreeNode node, TreeNode par) {
        if (node != null) {
            dfs(node.left, node);
            dfs(node.right, node);

            if (par == null && !covered.contains(node) ||
                    !covered.contains(node.left) ||
                    !covered.contains(node.right)) {
                ans++;
                covered.add(node);
                covered.add(par);
                covered.add(node.left);
                covered.add(node.right);
            }
        }
    }
}
