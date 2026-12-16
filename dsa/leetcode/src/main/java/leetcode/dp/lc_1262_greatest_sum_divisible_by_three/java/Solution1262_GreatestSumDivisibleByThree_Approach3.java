package leetcode.dp.lc_1262_greatest_sum_divisible_by_three.java;

// Problem: Greatest Sum Divisible by Three
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/greatest-sum-divisible-by-three/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1262 - Greatest Sum Divisible by Three (Medium)
 *
 * Given an integer array nums, return the maximum possible sum of elements of the array such that it is
 * divisible by three.
 *
 * Example 1:
 *
 * Input: nums = [3,6,5,1,8]
 * Output: 18
 * Explanation: Pick numbers 3, 6, 1 and 8 their sum is 18 (maximum sum divisible by 3).
 *
 * Example 2:
 *
 * Input: nums = [4]
 * Output: 0
 * Explanation: Since 4 is not divisible by 3, do not pick any number.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,4,4]
 * Output: 12
 * Explanation: Pick numbers 1, 3, 4 and 4 their sum is 12 (maximum sum divisible by 3).
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 4 * 10^4
 *
 * - 1 <= nums[i] <= 10^4
 */
public class Solution1262_GreatestSumDivisibleByThree_Approach3 {

    public int maxSumDivThree(int[] nums) {
        int[] f = { 0, Integer.MIN_VALUE, Integer.MIN_VALUE };
        for (int num : nums) {
            int[] g = new int[3];
            System.arraycopy(f, 0, g, 0, 3);
            for (int i = 0; i < 3; ++i) {
                g[(i + (num % 3)) % 3] = Math.max(
                    g[(i + (num % 3)) % 3],
                    f[i] + num
                );
            }
            f = g;
        }
        return f[0];
    }
}
