package leetcode.trees.lc_2583_kth_largest_sum_in_a_binary_tree.java;

// Problem: Kth Largest Sum in a Binary Tree
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/kth-largest-sum-in-a-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2583 - Kth Largest Sum in a Binary Tree (Medium)
 *
 * You are given the root of a binary tree and a positive integer k.
 *
 * The level sum in the tree is the sum of the values of the nodes that are on the same level.
 *
 * Return the k^th largest level sum in the tree (not necessarily distinct). If there are fewer than k
 * levels in the tree, return -1.
 *
 * Note that two nodes are on the same level if they have the same distance from the root.
 *
 * Example 1:
 *
 * Input: root = [5,8,9,2,1,3,7,4,6], k = 2
 * Output: 13
 * Explanation: The level sums are the following:
 * - Level 1: 5.
 * - Level 2: 8 + 9 = 17.
 * - Level 3: 2 + 1 + 3 + 7 = 13.
 * - Level 4: 4 + 6 = 10.
 * The 2^nd largest level sum is 13.
 *
 * Example 2:
 *
 * Input: root = [1,2,null,3], k = 1
 * Output: 3
 * Explanation: The largest level sum is 3.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is n.
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= Node.val <= 10^6
 *
 * - 1 <= k <= n
 */
public class Solution2583_KthLargestSumInABinaryTree_Approach2 {

    public long kthLargestLevelSum(TreeNode root, int k) {
        // min heap of size k
        // at the end, top element is kth largest
        PriorityQueue<Long> pq = new PriorityQueue<>();

        Queue<TreeNode> bfsQueue = new LinkedList<>();
        bfsQueue.add(root);
        while (!bfsQueue.isEmpty()) {
            //level order traversal
            int size = bfsQueue.size();
            long sum = 0;
            for (int i = 0; i < size; i++) {
                TreeNode poppedNode = bfsQueue.remove();
                sum += poppedNode.val;
                if (poppedNode.left != null) {
                    //add left child
                    bfsQueue.add(poppedNode.left);
                }
                if (poppedNode.right != null) {
                    // add right child
                    bfsQueue.add(poppedNode.right);
                }
            }
            pq.add(sum);
            if (pq.size() > k) {
                // evict top element
                pq.remove();
            }
        }
        if (pq.size() < k) return -1;
        return pq.peek();
    }
}
