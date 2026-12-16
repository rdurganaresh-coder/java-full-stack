package leetcode.trees.lc_2916_subarrays_distinct_element_sum_of_squares_ii.java;

// Problem: Subarrays Distinct Element Sum of Squares II
// Approach 2/3: ✅ Snowball Subarrays II | Fenwick Tree | O(nlogn) Explained | Beats 100%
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
public class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2 {
    public int sumCounts(int[] nums) {
        final long MOD = 1_000_000_007;
        int n = nums.length;
        long[] cnt = new long[n + 1], tot = new long[n + 1];  // Fenwick trees over previous-copy positions, stored right to left
        Map<Integer, Integer> last = new HashMap<>();
        long ans = 0;
        for (int r = 0; r < n; r++) {
            int p = last.getOrDefault(nums[r], -1);
            long c = 0, s = 0;
            for (int i = n - p - 1; i > 0; i -= i & -i) {  // boxes 1..n-p-1 hold the positions > p
                c += cnt[i];
                s += tot[i];
            }
            long gain = (long) (r - p) * (r - p) - 2 * (s - p * c);  // at most 1e10
            ans = (ans + (n - r) * gain) % MOD;
            for (int i = n - p; i <= n; i += i & -i) {  // insert p; p = -1 lands past the end and is skipped
                cnt[i]++;
                tot[i] += p;
            }
            last.put(nums[r], r);
        }
        return (int) ans;
    }
}
