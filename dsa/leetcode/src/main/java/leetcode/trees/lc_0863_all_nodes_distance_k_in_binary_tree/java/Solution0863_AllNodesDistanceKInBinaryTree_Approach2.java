package leetcode.trees.lc_0863_all_nodes_distance_k_in_binary_tree.java;

// Problem: All Nodes Distance K in Binary Tree
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/

import java.util.*;

//Just store the value for parent values of the nodes in a map and just do bfs as we do in graph.

/**
 * [PROBLEM STATEMENT]
 * #863 - All Nodes Distance K in Binary Tree (Medium)
 *
 * Given the root of a binary tree, the value of a target node target, and an integer k, return an array of
 * the values of all nodes that have a distance k from the target node.
 *
 * You can return the answer in any order.
 *
 * Example 1:
 *
 * Input: root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
 * Output: [7,4,1]
 * Explanation: The nodes that are a distance 2 from the target node (with value 5) have values 7, 4, and 1.
 *
 * Example 2:
 *
 * Input: root = [1], target = 1, k = 3
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 500].
 *
 * - 0 <= Node.val <= 500
 *
 * - All the values Node.val are unique.
 *
 * - target is the value of one of the nodes in the tree.
 *
 * - 0 <= k <= 1000
 */
public class Solution0863_AllNodesDistanceKInBinaryTree_Approach2 {

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        HashMap<TreeNode, TreeNode> map = new HashMap<>();
        //First bfs to make a mapping to the parent nodes
        Queue<TreeNode> q1 = new LinkedList<>();
        q1.offer(root);
        while (!q1.isEmpty()) {
            int size = q1.size();
            for (int i = 0; i < size; i++) {
                TreeNode cur = q1.poll();
                if (cur.left != null) {
                    q1.offer(cur.left);
                    map.put(cur.left, cur);
                }
                if (cur.right != null) {
                    q1.offer(cur.right);
                    map.put(cur.right, cur);
                }
            }
        }
        //Now do the bfs
        //Same as we do in graphs with a visited set
        Queue<TreeNode> q2 = new LinkedList<>();
        HashSet<TreeNode> vis = new HashSet<>();
        List<Integer> ans = new ArrayList<>();
        int dis = 0;
        q2.offer(target);
        while (!q2.isEmpty()) {
            int size = q2.size();
            for (int i = 0; i < size; i++) {
                TreeNode cur = q2.poll();
                if (!vis.contains(cur)) {
                    if (cur.left != null) q2.offer(cur.left);
                    if (cur.right != null) q2.offer(cur.right);
                    if (map.get(cur) != null) q2.offer(map.get(cur));
                    if (dis == k) {
                        ans.add(cur.val);
                    }
                }
                vis.add(cur);
            }
            dis++;
        }
        return ans;
    }
}
