package leetcode.math_bits.lc_0891_sum_of_subsequence_widths.java;

// Problem: Sum of Subsequence Widths
// Approach 2/3: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊
// Source: https://leetcode.com/problems/sum-of-subsequence-widths/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #891 - Sum of Subsequence Widths (Hard)
 *
 * The width of a sequence is the difference between the maximum and minimum elements in the sequence.
 *
 * Given an array of integers nums, return the sum of the widths of all the non-empty subsequences of nums.
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * A subsequence is a sequence that can be derived from an array by deleting some or no elements without
 * changing the order of the remaining elements. For example, [3,6,2,7] is a subsequence of the array
 * [0,3,1,6,2,2,7].
 *
 * Example 1:
 *
 * Input: nums = [2,1,3]
 * Output: 6
 * Explanation: The subsequences are [1], [2], [3], [2,1], [2,3], [1,3], [2,1,3].
 * The corresponding widths are 0, 0, 0, 1, 1, 2, 2.
 * The sum of these widths is 6.
 *
 * Example 2:
 *
 * Input: nums = [2]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution0891_SumOfSubsequenceWidths_Approach2 {
    public int sumSubseqWidths(int[] nums) {
        int len = nums.length;
        int MOD = (int) Math.pow(10, 9) + 7;

        long[] cal = new long[len];
        long sum = 0;
        for(int i = 1;i < len;i++){
            cal[i] = (cal[i] + (sum+1)%MOD)%MOD;
            sum = (sum + cal[i])%MOD;
            cal[i] = (cal[i] + cal[i-1])%MOD;
        }

        Arrays.sort(nums);
        long ans = 0;
        long ttl = 0;
        for(int i = 0;i < len-1;i++){
            int diff = nums[i+1] - nums[i];
            ttl += cal[len-1-i];
            ttl -= cal[i];

            ans = (ans + (diff*ttl)%MOD)%MOD;
        }

        return (int)ans;
    }
}
