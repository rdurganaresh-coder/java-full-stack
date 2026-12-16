package leetcode.trees.lc_2049_count_nodes_with_the_highest_score.java;

// Problem: Count Nodes With the Highest Score
// Approach 1/2: Simple Beginner Friendly Optimized Recursive Solution
// Source: https://leetcode.com/problems/count-nodes-with-the-highest-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2049 - Count Nodes With the Highest Score (Medium)
 *
 * There is a binary tree rooted at 0 consisting of n nodes. The nodes are labeled from 0 to n - 1. You are
 * given a 0-indexed integer array parents representing the tree, where parents[i] is the parent of node i.
 * Since node 0 is the root, parents[0] == -1.
 *
 * Each node has a score. To find the score of a node, consider if the node and the edges connected to it
 * were removed. The tree would become one or more non-empty subtrees. The size of a subtree is the number
 * of the nodes in it. The score of the node is the product of the sizes of all those subtrees.
 *
 * Return the number of nodes that have the highest score.
 *
 * Example 1:
 *
 * Input: parents = [-1,2,0,2,0]
 * Output: 3
 * Explanation:
 * - The score of node 0 is: 3 * 1 = 3
 * - The score of node 1 is: 4 = 4
 * - The score of node 2 is: 1 * 1 * 2 = 2
 * - The score of node 3 is: 4 = 4
 * - The score of node 4 is: 4 = 4
 * The highest score is 4, and three nodes (node 1, node 3, and node 4) have the highest score.
 *
 * Example 2:
 *
 * Input: parents = [-1,2,0]
 * Output: 2
 * Explanation:
 * - The score of node 0 is: 2 = 2
 * - The score of node 1 is: 2 = 2
 * - The score of node 2 is: 1 * 1 = 1
 * The highest score is 2, and two nodes (node 0 and node 1) have the highest score.
 *
 * Constraints:
 *
 * - n == parents.length
 *
 * - 2 <= n <= 10^5
 *
 * - parents[0] == -1
 *
 * - 0 <= parents[i] <= n - 1 for i != 0
 *
 * - parents represents a valid binary tree.
 */
public class Solution2049_CountNodesWithTheHighestScore_Approach1 {
    public int countHighestScoreNodes(int[] parents) {
        TreeNode root = create(parents); // create the Tree
        long[] score = new long[parents.length];// array to store the score
        scores(root, score, parents.length);// count scores

        long max = findMax(score);// find maximum score
        int count = 0;
        for(long n : score){// count the occurances of maximum score
            if(n==max){
                count++;
            }
        }
        return count;
    }
   // Creating the binary tree
    private TreeNode create(int[] arr){
        TreeNode[] tree = new TreeNode[arr.length];
        for(int i=0; i<arr.length; i++){
            tree[i] = new TreeNode(i);
        }
        for(int i=1; i<arr.length; i++){
            if(tree[arr[i]].left==null){
                tree[arr[i]].left = tree[i];
            } else {
                tree[arr[i]].right = tree[i];
            }
        }
        return tree[0];
    }
   // Compute scores using DFS
    private int scores(TreeNode root, long[] arr, int size){
        if(root==null){// base case
            return 0;
        }
        int leftCount = scores(root.left, arr, size);
        int rightCount = scores(root.right, arr, size);
        int currCount = leftCount + rightCount + 1;
        arr[root.val] = 1L * (leftCount!=0?leftCount:1) * (rightCount!=0?rightCount:1) * (size - currCount!=0?size - currCount:1); // formula to calculate score
        return currCount;
    }
    // calculate maximum score
    private long findMax(long[] arr){
        long max = -1;
        for(long n : arr){
            max = Math.max(max, n);
        }
        return max;
    }
}
