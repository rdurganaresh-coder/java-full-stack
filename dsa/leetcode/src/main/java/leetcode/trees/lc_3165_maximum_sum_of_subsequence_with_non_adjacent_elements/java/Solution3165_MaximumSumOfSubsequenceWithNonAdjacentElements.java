package leetcode.trees.lc_3165_maximum_sum_of_subsequence_with_non_adjacent_elements.java;

// Problem: Maximum Sum of Subsequence With Non-adjacent Elements
// Approach 1/1: 🚀 [Java] Optimal O(N + Q log N) Segment Tree | House Robber DP | 100% Beat & No -INF
// Source: https://leetcode.com/problems/maximum-sum-of-subsequence-with-non-adjacent-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3165 - Maximum Sum of Subsequence With Non-adjacent Elements (Hard)
 *
 * You are given an array nums consisting of integers. You are also given a 2D array queries, where
 * queries[i] = [pos_i, x_i].
 *
 * For query i, we first set nums[pos_i] equal to x_i, then we calculate the answer to query i which is the
 * maximum sum of a subsequence of nums where no two adjacent elements are selected.
 *
 * Return the sum of the answers to all queries.
 *
 * Since the final answer may be very large, return it modulo 10^9 + 7.
 *
 * A subsequence is an array that can be derived from another array by deleting some or no elements without
 * changing the order of the remaining elements.
 *
 * Example 1:
 *
 * Input: nums = [3,5,9], queries = [[1,-2],[0,-3]]
 *
 * Output: 21
 *
 * Explanation:
 *
 * After the 1^st query, nums = [3,-2,9] and the maximum sum of a subsequence with non-adjacent elements is
 * 3 + 9 = 12.
 *
 * After the 2^nd query, nums = [-3,-2,9] and the maximum sum of a subsequence with non-adjacent elements is 9.
 *
 * Example 2:
 *
 * Input: nums = [0,-1], queries = [[0,-5]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * After the 1^st query, nums = [-5,-1] and the maximum sum of a subsequence with non-adjacent elements is 0
 * (choosing an empty subsequence).
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^4
 *
 * - -10^5 <= nums[i] <= 10^5
 *
 * - 1 <= queries.length <= 5 * 10^4
 *
 * - queries[i] == [pos_i, x_i]
 *
 * - 0 <= pos_i <= nums.length - 1
 *
 * - -10^5 <= x_i <= 10^5
 */
public class Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements {
    private static final long MOD = 1_000_000_007L;
    private long[][] tree;

    private void merge(int node, int lc, int rc) {
        long a00 = tree[lc][0], a01 = tree[lc][1], a10 = tree[lc][2], a11 = tree[lc][3];
        long b00 = tree[rc][0], b01 = tree[rc][1], b10 = tree[rc][2], b11 = tree[rc][3];

        tree[node][0] = Math.max(a00 + b10, a01 + b00);
        tree[node][1] = Math.max(a00 + b11, a01 + b01);
        tree[node][2] = Math.max(a10 + b10, a11 + b00);
        tree[node][3] = Math.max(a10 + b11, a11 + b01);
    }

    private void build(int node, int l, int r, int[] nums) {
        if (l == r) {
            tree[node][0] = 0L;
            tree[node][1] = 0L;
            tree[node][2] = 0L;
            tree[node][3] = Math.max(0L, (long) nums[l]);
            return;
        }
        int mid = l + (r - l) / 2;
        int lc = 2 * node, rc = 2 * node + 1;
        build(lc, l, mid, nums);
        build(rc, mid + 1, r, nums);
        merge(node, lc, rc);
    }

    private void update(int node, int l, int r, int pos, int val) {
        if (l == r) {
            tree[node][0] = 0L;
            tree[node][1] = 0L;
            tree[node][2] = 0L;
            tree[node][3] = Math.max(0L, (long) val);
            return;
        }
        int mid = l + (r - l) / 2;
        int lc = 2 * node, rc = 2 * node + 1;
        if (pos <= mid) update(lc, l, mid, pos, val);
        else update(rc, mid + 1, r, pos, val);
        merge(node, lc, rc);
    }

    public int maximumSumSubsequence(int[] nums, int[][] queries) {
        int n = nums.length;
        tree = new long[4 * n][4];
        build(1, 0, n - 1, nums);

        long totalSum = 0;
        for (int[] q : queries) {
            update(1, 0, n - 1, q[0], q[1]);
            totalSum = (totalSum + tree[1][3]) % MOD;
        }
        return (int) totalSum;
    }
}
