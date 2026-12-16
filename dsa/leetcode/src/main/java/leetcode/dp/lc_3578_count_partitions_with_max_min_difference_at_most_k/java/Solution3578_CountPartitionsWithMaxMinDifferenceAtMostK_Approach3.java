package leetcode.dp.lc_3578_count_partitions_with_max_min_difference_at_most_k.java;

// Problem: Count Partitions With Max-Min Difference at Most K
// Approach 3/3: [Java/C++/Python] Mono Deque + DP
// Source: https://leetcode.com/problems/count-partitions-with-max-min-difference-at-most-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3578 - Count Partitions With Max-Min Difference at Most K (Medium)
 *
 * You are given an integer array nums and an integer k. Your task is to partition nums into one or more
 * non-empty contiguous segments such that in each segment, the difference between its maximum and minimum
 * elements is at most k.
 *
 * Return the total number of ways to partition nums under this condition.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [9,4,1,3,7], k = 4
 *
 * Output: 6
 *
 * Explanation:
 *
 * There are 6 valid partitions where the difference between the maximum and minimum elements in each
 * segment is at most k = 4:
 *
 * - [[9], [4], [1], [3], [7]]
 *
 * - [[9], [4], [1], [3, 7]]
 *
 * - [[9], [4], [1, 3], [7]]
 *
 * - [[9], [4, 1], [3], [7]]
 *
 * - [[9], [4, 1], [3, 7]]
 *
 * - [[9], [4, 1, 3], [7]]
 *
 * Example 2:
 *
 * Input: nums = [3,3,4], k = 0
 *
 * Output: 2
 *
 * Explanation:
 *
 * There are 2 valid partitions that satisfy the given conditions:
 *
 * - [[3], [3], [4]]
 *
 * - [[3, 3], [4]]
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 5 * 10^4
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 0 <= k <= 10^9
 */
public class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3 {
    public int countPartitions(int[] A, int k) {
            int n = A.length, mod = 1_000_000_007, acc = 1;
            int[] dp = new int[n + 1];
            dp[0] = 1;
    
            Deque<Integer> minq = new ArrayDeque<>();
            Deque<Integer> maxq = new ArrayDeque<>();
            for (int i = 0, j = 0; j < n; ++j) {
                while (!maxq.isEmpty() && A[j] > A[maxq.peekLast()])
                    maxq.pollLast();
                maxq.addLast(j);
    
                while (!minq.isEmpty() && A[j] < A[minq.peekLast()])
                    minq.pollLast();
                minq.addLast(j);
    
                while (A[maxq.peekFirst()] - A[minq.peekFirst()] > k) {
                    acc = (acc - dp[i++] + mod) % mod;
                    if (minq.peekFirst() < i)
                        minq.pollFirst();
                    if (maxq.peekFirst() < i)
                        maxq.pollFirst();
                }
    
                dp[j + 1] = acc;
                acc = (acc + dp[j + 1]) % mod;
            }
    
            return dp[n];
        }
}
