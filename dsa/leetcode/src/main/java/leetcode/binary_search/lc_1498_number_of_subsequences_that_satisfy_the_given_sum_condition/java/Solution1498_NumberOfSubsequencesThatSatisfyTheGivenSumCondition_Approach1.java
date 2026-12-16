package leetcode.binary_search.lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition.java;

// Problem: Number of Subsequences That Satisfy the Given Sum Condition
// Approach 1/3: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 99.52% 🔥 | 🌟 O(N * Log N) 🌟 | 🔥 Greedy 🔥
// Source: https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1498 - Number of Subsequences That Satisfy the Given Sum Condition (Medium)
 *
 * You are given an array of integers nums and an integer target.
 *
 * Return the number of non-empty subsequences of nums such that the sum of the minimum and maximum element
 * on it is less or equal to target. Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [3,5,6,7], target = 9
 * Output: 4
 * Explanation: There are 4 subsequences that satisfy the condition.
 * [3] -> Min value + max value <= target (3 + 3 <= 9)
 * [3,5] -> (3 + 5 <= 9)
 * [3,5,6] -> (3 + 6 <= 9)
 * [3,6] -> (3 + 6 <= 9)
 *
 * Example 2:
 *
 * Input: nums = [3,3,6,8], target = 10
 * Output: 6
 * Explanation: There are 6 subsequences that satisfy the condition. (nums can have repeated numbers).
 * [3] , [3] , [3,3], [3,6] , [3,6] , [3,3,6]
 *
 * Example 3:
 *
 * Input: nums = [2,3,3,4,6,7], target = 12
 * Output: 61
 * Explanation: There are 63 non-empty subsequences, two of them do not satisfy the condition ([6,7], [7]).
 * Number of valid subsequences (63 - 2 = 61).
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^6
 *
 * - 1 <= target <= 10^6
 */
public class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach1 
{
    public int numSubseq(int[] nums, int target) 
    {
        final int MOD = 1_000_000_007;
        int n = nums.length;

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: Precompute powers of 2 up to n
        int[] powers = new int[n];
        powers[0] = 1;
        for (int i = 1; i < n; i++) 
        {
            powers[i] = (powers[i - 1] * 2) % MOD;
        }

        // Step 3: Initialize two pointers
        int left = 0;
        int right = n - 1;
        int result = 0;

        // Step 4: Two-pointer approach to count valid subsequences
        while (left <= right) 
        {
            if (nums[left] + nums[right] <= target) 
            {
                // Step 4.1: All subsets between left and right are valid
                result = (result + powers[right - left]) % MOD;
                left++;
            } 
            else 
            {
                // Step 4.2: Try smaller max if condition fails
                right--;
            }
        }

        // Step 5: Return the result modulo 10^9 + 7
        return result;
    }
}
