package leetcode.trees.lc_3569_maximize_count_of_distinct_primes_after_split.java;

// Problem: Maximize Count of Distinct Primes After Split
// Approach 3/3: Maximize Count of Distinct Primes After Split
// Source: https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3569 - Maximize Count of Distinct Primes After Split (Hard)
 *
 * You are given an integer array nums having length n and a 2D integer array queries where queries[i] =
 * [idx, val].
 *
 * For each query:
 *
 * - Update nums[idx] = val.
 *
 * - Choose an integer k with 1 <= k < n to split the array into the non-empty prefix nums[0..k-1] and
 * suffix nums[k..n-1] such that the sum of the counts of distinct prime values in each part is maximum.
 *
 * Note: The changes made to the array in one query persist into the next query.
 *
 * Return an array containing the result for each query, in the order they are given.
 *
 * Example 1:
 *
 * Input: nums = [2,1,3,1,2], queries = [[1,2],[3,3]]
 *
 * Output: [3,4]
 *
 * Explanation:
 *
 * - Initially nums = [2, 1, 3, 1, 2].
 *
 * - After 1^st query, nums = [2, 2, 3, 1, 2]. Split nums into [2] and [2, 3, 1, 2]. [2] consists of 1
 * distinct prime and [2, 3, 1, 2] consists of 2 distinct primes. Hence, the answer for this query is 1 + 2
 * = 3.
 *
 * - After 2^nd query, nums = [2, 2, 3, 3, 2]. Split nums into [2, 2, 3] and [3, 2] with an answer of 2 + 2 = 4.
 *
 * - The output is [3, 4].
 *
 * Example 2:
 *
 * Input: nums = [2,1,4], queries = [[0,1]]
 *
 * Output: [0]
 *
 * Explanation:
 *
 * - Initially nums = [2, 1, 4].
 *
 * - After 1^st query, nums = [1, 1, 4]. There are no prime numbers in nums, hence the answer for this query
 * is 0.
 *
 * - The output is [0].
 *
 * Constraints:
 *
 * - 2 <= n == nums.length <= 5 * 10^4
 *
 * - 1 <= queries.length <= 5 * 10^4
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - 0 <= queries[i][0] < nums.length
 *
 * - 1 <= queries[i][1] <= 10^5
 */
public class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3 {
    private int[] tree;
    private int[] lazy;
    private int n;

    private void push(int v) {
        if (lazy[v] != 0) {
            tree[2 * v] += lazy[v];
            lazy[2 * v] += lazy[v];
            tree[2 * v + 1] += lazy[v];
            lazy[2 * v + 1] += lazy[v];
            lazy[v] = 0;
        }
    }

    private void update(int v, int tl, int tr, int l, int r, int val) {
        if (l > r) return;
        if (l == tl && r == tr) {
            tree[v] += val;
            lazy[v] += val;
            return;
        }
        push(v);
        int tm = (tl + tr) / 2;
        update(2 * v, tl, tm, l, Math.min(r, tm), val);
        update(2 * v + 1, tm + 1, tr, Math.max(l, tm + 1), r, val);
        tree[v] = Math.max(tree[2 * v], tree[2 * v + 1]);
    }

    private void modifyPrime(int p, Map<Integer, ArrayList<Integer>> d, int val) {
        ArrayList<Integer> list = d.get(p);
        if (list == null || list.isEmpty()) return;
        update(1, 1, n - 1, list.get(0) + 1, n - 1, val);
        update(1, 1, n - 1, 1, list.get(list.size() - 1), val);
    }

    public int[] maximumCount(int[] nums, int[][] queries) {
        n = nums.length;
        int maxV = 100005;
        boolean[] isP = new boolean[maxV];
        Arrays.fill(isP, true);
        isP[0] = isP[1] = false;
        for (int i = 2; i * i < maxV; i++) {
            if (isP[i]) {
                for (int j = i * i; j < maxV; j += i) {
                    isP[j] = false;
                }
            }
        }

        tree = new int[4 * n];
        lazy = new int[4 * n];

        Map<Integer, ArrayList<Integer>> d = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            if (isP[x]) {
                d.putIfAbsent(x, new ArrayList<>());
                d.get(x).add(i);
            }
        }

        for (int p : d.keySet()) {
            modifyPrime(p, d, 1);
        }

        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int idx = queries[q][0];
            int val = queries[q][1];
            int old = nums[idx];

            if (old == val) {
                ans[q] = tree[1];
                continue;
            }

            if (isP[old]) {
                modifyPrime(old, d, -1);
                ArrayList<Integer> list = d.get(old);
                int pos = Collections.binarySearch(list, idx);
                list.remove(pos);
                modifyPrime(old, d, 1);
            }

            nums[idx] = val;

            if (isP[val]) {
                d.putIfAbsent(val, new ArrayList<>());
                modifyPrime(val, d, -1);
                ArrayList<Integer> list = d.get(val);
                int pos = Collections.binarySearch(list, idx);
                if (pos < 0) pos = -(pos + 1);
                list.add(pos, idx);
                modifyPrime(val, d, 1);
            }

            ans[q] = tree[1];
        }

        return ans;
    }
}
