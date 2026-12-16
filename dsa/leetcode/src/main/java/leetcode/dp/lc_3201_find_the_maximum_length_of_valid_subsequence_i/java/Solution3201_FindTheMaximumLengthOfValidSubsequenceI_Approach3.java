package leetcode.dp.lc_3201_find_the_maximum_length_of_valid_subsequence_i.java;

// Problem: Find the Maximum Length of Valid Subsequence I
// Approach 3/3: Easy Solution || beats 100% || example walkthrough 
// Source: https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3201 - Find the Maximum Length of Valid Subsequence I (Medium)
 *
 * You are given an integer array nums.
 *
 * A subsequence sub of nums with length x is called valid if it satisfies:
 *
 * - (sub[0] + sub[1]) % 2 == (sub[1] + sub[2]) % 2 == ... == (sub[x - 2] + sub[x - 1]) % 2.
 *
 * Return the length of the longest valid subsequence of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The longest valid subsequence is [1, 2, 3, 4].
 *
 * Example 2:
 *
 * Input: nums = [1,2,1,1,2,1,2]
 *
 * Output: 6
 *
 * Explanation:
 *
 * The longest valid subsequence is [1, 2, 1, 2, 1, 2].
 *
 * Example 3:
 *
 * Input: nums = [1,3]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The longest valid subsequence is [1, 3].
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 2 * 10^5
 *
 * - 1 <= nums[i] <= 10^7
 */
public class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3 {
    public int maximumLength(int[] nums) {
        int cnt1 = 0, cnt2 = 0;
        for (int num : nums) {
            if (num % 2 == 0) cnt1++;
            else cnt2++;
        }

        int eve = 0, odd = 0;
        for (int num : nums) {
            if (num % 2 == 0)
                eve = Math.max(eve, odd + 1);
            else
                odd = Math.max(odd, eve + 1);
        }

        return Math.max(Math.max(cnt1, cnt2), Math.max(eve, odd));
    }
}
