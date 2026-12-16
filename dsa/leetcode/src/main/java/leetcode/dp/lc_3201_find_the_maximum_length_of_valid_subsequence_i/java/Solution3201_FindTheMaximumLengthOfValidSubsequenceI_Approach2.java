package leetcode.dp.lc_3201_find_the_maximum_length_of_valid_subsequence_i.java;

// Problem: Find the Maximum Length of Valid Subsequence I
// Approach 2/3: 💥 Find the Max Length of Valid Subsequence I – Full Parity Domination 💻🧠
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
public class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2 {
    public int maximumLength(int[] nums) {
        int countEven = 0;
        int countOdd = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                countEven++;
            } else {
                countOdd++;
            }
        }

        int evenDp = 0;
        int oddDp = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                evenDp = Math.max(evenDp, oddDp + 1);
            } else {
                oddDp = Math.max(oddDp, evenDp + 1);
            }
        }

        return Math.max(Math.max(countEven, countOdd), Math.max(evenDp, oddDp));
    }
}
