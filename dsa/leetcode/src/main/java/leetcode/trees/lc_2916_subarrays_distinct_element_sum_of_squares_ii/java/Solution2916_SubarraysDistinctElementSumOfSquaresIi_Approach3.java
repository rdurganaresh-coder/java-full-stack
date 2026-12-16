package leetcode.trees.lc_2916_subarrays_distinct_element_sum_of_squares_ii.java;

// Problem: Subarrays Distinct Element Sum of Squares II
// Approach 3/3: 594ms | Beats 10.39% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
// Source: https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2916 - Subarrays Distinct Element Sum of Squares II (Hard)
 *
 * You are given a 0-indexed integer array nums.
 *
 * The distinct count of a subarray of nums is defined as:
 *
 * - Let nums[i..j] be a subarray of nums consisting of all the indices from i to j such that 0 <= i <= j <
 * nums.length. Then the number of distinct values in nums[i..j] is called the distinct count of nums[i..j].
 *
 * Return the sum of the squares of distinct counts of all subarrays of nums.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [1,2,1]
 * Output: 15
 * Explanation: Six possible subarrays are:
 * [1]: 1 distinct value
 * [2]: 1 distinct value
 * [1]: 1 distinct value
 * [1,2]: 2 distinct values
 * [2,1]: 2 distinct values
 * [1,2,1]: 2 distinct values
 * The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 + 2^2 + 2^2 +
 * 2^2 = 15.
 *
 * Example 2:
 *
 * Input: nums = [2,2]
 * Output: 3
 * Explanation: Three possible subarrays are:
 * [2]: 1 distinct value
 * [2]: 1 distinct value
 * [2,2]: 1 distinct value
 * The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 = 3.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3 {
    static final int MOD = 1000000007;
    static class Node {
        long sum, sumsq, lazy;
    }
    Node[] tree;
    int n;
    void push(int v, int tl, int tr) {
        if (tree[v].lazy != 0 && tl != tr) {
            int mid = (tl + tr) >> 1;
            int llen = mid - tl + 1, rlen = tr - mid;
            long add = tree[v].lazy;
            tree[v << 1].sumsq = (tree[v << 1].sumsq + 2 * add * tree[v << 1].sum + add * add % MOD * llen) % MOD;
            tree[v << 1].sum = (tree[v << 1].sum + add * llen) % MOD;
            tree[v << 1].lazy = (tree[v << 1].lazy + add) % MOD;
            tree[v << 1 | 1].sumsq = (tree[v << 1 | 1].sumsq + 2 * add * tree[v << 1 | 1].sum + add * add % MOD * rlen) % MOD;
            tree[v << 1 | 1].sum = (tree[v << 1 | 1].sum + add * rlen) % MOD;
            tree[v << 1 | 1].lazy = (tree[v << 1 | 1].lazy + add) % MOD;
            tree[v].lazy = 0;
        }
    }
    void update(int v, int tl, int tr, int l, int r, long add) {
        if (l > r) return;
        if (l == tl && r == tr) {
            int len = tr - tl + 1;
            tree[v].sumsq = (tree[v].sumsq + 2 * add * tree[v].sum + add * add % MOD * len) % MOD;
            tree[v].sum = (tree[v].sum + add * len) % MOD;
            tree[v].lazy = (tree[v].lazy + add) % MOD;
            return;
        }
        push(v, tl, tr);
        int mid = (tl + tr) >> 1;
        update(v << 1, tl, mid, l, Math.min(r, mid), add);
        update(v << 1 | 1, mid + 1, tr, Math.max(l, mid + 1), r, add);
        tree[v].sum = (tree[v << 1].sum + tree[v << 1 | 1].sum) % MOD;
        tree[v].sumsq = (tree[v << 1].sumsq + tree[v << 1 | 1].sumsq) % MOD;
    }
    long query(int v, int tl, int tr, int l, int r) {
        if (l > r) return 0;
        if (l == tl && r == tr) return tree[v].sumsq;
        push(v, tl, tr);
        int mid = (tl + tr) >> 1;
        return (query(v << 1, tl, mid, l, Math.min(r, mid)) + query(v << 1 | 1, mid + 1, tr, Math.max(l, mid + 1), r)) % MOD;
    }
    public int sumCounts(int[] nums) {
        n = nums.length;
        tree = new Node[4 * n];
        for (int i = 0; i < tree.length; i++) tree[i] = new Node();
        int[] last = new int[100001];
        Arrays.fill(last, -1);
        long ans = 0;
        for (int r = 0; r < n; r++) {
            int prv = last[nums[r]];
            if (prv + 1 <= r - 1) update(1, 0, n - 1, prv + 1, r - 1, 1);
            update(1, 0, n - 1, r, r, 1);
            ans = (ans + query(1, 0, n - 1, 0, r)) % MOD;
            last[nums[r]] = r;
        }
        return (int) ans;
    }
}
