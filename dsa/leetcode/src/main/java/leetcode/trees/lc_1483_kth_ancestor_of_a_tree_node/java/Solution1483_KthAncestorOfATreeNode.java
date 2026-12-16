package leetcode.trees.lc_1483_kth_ancestor_of_a_tree_node.java;

// Problem: Kth Ancestor of a Tree Node
// Approach 1/1: Simple 2D DP (Binary Lifting) | Intuition & Visual Tracer | Clean & Easy | Binary Lifting | DP
// Source: https://leetcode.com/problems/kth-ancestor-of-a-tree-node/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1483 - Kth Ancestor of a Tree Node (Hard)
 *
 * You are given a tree with n nodes numbered from 0 to n - 1 in the form of a parent array parent where
 * parent[i] is the parent of i^th node. The root of the tree is node 0. Find the k^th ancestor of a given
 * node.
 *
 * The k^th ancestor of a tree node is the k^th node in the path from that node to the root node.
 *
 * Implement the TreeAncestor class:
 *
 * - TreeAncestor(int n, int[] parent) Initializes the object with the number of nodes in the tree and the
 * parent array.
 *
 * - int getKthAncestor(int node, int k) return the k^th ancestor of the given node node. If there is no
 * such ancestor, return -1.
 *
 * Example 1:
 *
 * Input
 * ["TreeAncestor", "getKthAncestor", "getKthAncestor", "getKthAncestor"]
 * [[7, [-1, 0, 0, 1, 1, 2, 2]], [3, 1], [5, 2], [6, 3]]
 * Output
 * [null, 1, 0, -1]
 *
 * Explanation
 * TreeAncestor treeAncestor = new TreeAncestor(7, [-1, 0, 0, 1, 1, 2, 2]);
 * treeAncestor.getKthAncestor(3, 1); // returns 1 which is the parent of 3
 * treeAncestor.getKthAncestor(5, 2); // returns 0 which is the grandparent of 5
 * treeAncestor.getKthAncestor(6, 3); // returns -1 because there is no such ancestor
 *
 * Constraints:
 *
 * - 1 <= k <= n <= 5 * 10^4
 *
 * - parent.length == n
 *
 * - parent[0] == -1
 *
 * - 0 <= parent[i] < n for all 0 < i < n
 *
 * - 0 <= node < n
 *
 * - There will be at most 5 * 10^4 queries.
 */
public class Solution1483_KthAncestorOfATreeNode {
    class TreeAncestor {
        int[][] dp;
        int maxRow;
        
        public TreeAncestor(int n, int[] parent) {
            maxRow = (int)(Math.log(n)/Math.log(2))+1;
            dp = new int[maxRow][n];
            dp[0] = parent;
            for(int i=1; i<maxRow ;i++){
                for(int j=0;j<n;j++){
                    int pre = dp[i-1][j];
                    dp[i][j] = pre==-1 ? -1 : dp[i-1][pre];
                }
            }
        }
        
        public int getKthAncestor(int node, int k) {
            int maxRow = this.maxRow;
            while(k>0 && node>-1){
                if(k >= 1<<maxRow){
                    node = dp[maxRow][node];
                    k-= 1<<maxRow;
                }else{
                    maxRow--;
                }
            }
            return node;
        }
    }
}
