package leetcode.trees.lc_3209_number_of_subarrays_with_and_value_of_k.java;

// Problem: Number of Subarrays With AND Value of K
// Approach 2/2: Just Count Streaks for every bit. Simple O(N) solution with O(1) space.
// Source: https://leetcode.com/problems/number-of-subarrays-with-and-value-of-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3209 - Number of Subarrays With AND Value of K (Hard)
 *
 * Given an array of integers nums and an integer k, return the number of subarrays of nums where the
 * bitwise AND of the elements of the subarray equals k.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1], k = 1
 *
 * Output: 6
 *
 * Explanation:
 *
 * All subarrays contain only 1's.
 *
 * Example 2:
 *
 * Input: nums = [1,1,2], k = 1
 *
 * Output: 3
 *
 * Explanation:
 *
 * Subarrays having an AND value of 1 are: [1,1,2], [1,1,2], [1,1,2].
 *
 * Example 3:
 *
 * Input: nums = [1,2,3], k = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * Subarrays having an AND value of 2 are: [1,2,3], [1,2,3].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i], k <= 10^9
 */
public class Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2 {
    public long countSubarrays(int[] nums, int k) {
        long res = 0;
        int n = nums.length, kStreak = 0;
        int[] bitStreak = new int[32];

        for(int i = 0; i < n; i++) {
            int largestKComplementStreak = 0;

            for(int j = 0; j < 32; j++) {
                if((nums[i] & (1 << j)) != 0) {
                    bitStreak[j]++;
                    if(((1 << j) & k) == 0) largestKComplementStreak = Math.max(largestKComplementStreak, bitStreak[j]);
                } else {
                    bitStreak[j] = 0;
                }
            }
            if((nums[i] & k) == k) {
                kStreak++;
                res += Math.max(0, kStreak-largestKComplementStreak);
            } else {
                kStreak = 0;
            }
        }

        return res;
    }
}
