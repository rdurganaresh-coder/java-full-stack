package leetcode.trees.lc_0096_unique_binary_search_trees.java;

// Problem: Unique Binary Search Trees
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/unique-binary-search-trees/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #96 - Unique Binary Search Trees (Medium)
 *
 * Given an integer n, return the number of structurally unique BST's (binary search trees) which has
 * exactly n nodes of unique values from 1 to n.
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: 5
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= n <= 19
 */
public class Solution0096_UniqueBinarySearchTrees {
    public int numTrees(int n) {
        int[] numTree = new int[n+1];
        numTree[0] = numTree[1] = 1;

        for(int nodes = 2; nodes < n+1; nodes++){
            int total = 0;
            for(int root = 1; root < nodes+1; root++){
                int left = root - 1;
                int right = nodes - root;
                total += numTree[left] * numTree[right];
            }
            numTree[nodes] = total;
        }
        return numTree[n];
    }
}
