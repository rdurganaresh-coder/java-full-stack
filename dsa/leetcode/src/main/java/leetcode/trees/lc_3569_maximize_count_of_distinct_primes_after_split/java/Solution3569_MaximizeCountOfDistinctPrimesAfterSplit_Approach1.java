package leetcode.trees.lc_3569_maximize_count_of_distinct_primes_after_split.java;

// Problem: Maximize Count of Distinct Primes After Split
// Approach 1/3: Java || Simple || Beats 94% || O(log n)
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
public class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1 {
    static final int MAXV = 100_001;

    private boolean[] isPrime = new boolean[MAXV];

    public Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1() {
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i < MAXV; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < MAXV; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

    class SegmentTree {
        int[] sum, max;
        int size;

        SegmentTree(int n) {
            size = 1;
            while (size < n + 2) size <<= 1;
            sum = new int[2 * size];
            max = new int[2 * size];
        }

        void pointAdd(int pos, int delta) {
            int i = pos + size;
            sum[i] += delta;
            max[i] = Math.max(sum[i], 0);
            for (i >>= 1; i > 0; i >>= 1) {
                sum[i] = sum[2 * i] + sum[2 * i + 1];
                max[i] = Math.max(max[2 * i], sum[2 * i] + max[2 * i + 1]);
            }
        }

        void applyRange(int from, int to, int delta) {
            if (from + 1 <= to) {
                pointAdd(from + 1, delta);
                pointAdd(to + 1, -delta);
            }
        }

        int getMax() {
            return max[1];
        }
    }

    public int[] maximumCount(int[] nums, int[][] queries) {
        int n = nums.length;

        SegmentTree segTree = new SegmentTree(n);
        Map<Integer, TreeSet<Integer>> primeIndices = new HashMap<>();
        int distinct = 0;

        // Initialize
        for (int i = 0; i < n; i++) {
            int v = nums[i];
            if (isPrime[v]) {
                primeIndices.computeIfAbsent(v, x -> new TreeSet<>()).add(i);
            }
        }

        for (int p : primeIndices.keySet()) {
            TreeSet<Integer> set = primeIndices.get(p);
            int first = set.first(), last = set.last();
            segTree.applyRange(first, last, +1);
            distinct++;
        }

        int[] result = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int idx = queries[q][0], val = queries[q][1];
            int old = nums[idx];

            if (old == val) {
                result[q] = distinct + segTree.getMax();
                continue;
            }

            // Remove old value
            if (isPrime[old]) {
                TreeSet<Integer> set = primeIndices.get(old);
                int f1 = set.first(), l1 = set.last();
                segTree.applyRange(f1, l1, -1);
                set.remove(idx);
                if (set.isEmpty()) {
                    primeIndices.remove(old);
                    distinct--;
                } else {
                    int f2 = set.first(), l2 = set.last();
                    segTree.applyRange(f2, l2, +1);
                }
            }

            // Add new value
            if (isPrime[val]) {
                if (!primeIndices.containsKey(val)) {
                    TreeSet<Integer> set = new TreeSet<>();
                    set.add(idx);
                    primeIndices.put(val, set);
                    segTree.applyRange(idx, idx, +1);
                    distinct++;
                } else {
                    TreeSet<Integer> set = primeIndices.get(val);
                    int f1 = set.first(), l1 = set.last();
                    segTree.applyRange(f1, l1, -1);
                    set.add(idx);
                    int f2 = set.first(), l2 = set.last();
                    segTree.applyRange(f2, l2, +1);
                }
            }

            nums[idx] = val;
            result[q] = distinct + segTree.getMax();
        }

        return result;
    }
}
