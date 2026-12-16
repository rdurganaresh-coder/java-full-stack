package leetcode.binary_search.lc_2554_maximum_number_of_integers_to_choose_from_a_range_i.java;

// Problem: Maximum Number of Integers to Choose From a Range I
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/maximum-number-of-integers-to-choose-from-a-range-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2554 - Maximum Number of Integers to Choose From a Range I (Medium)
 *
 * You are given an integer array banned and two integers n and maxSum. You are choosing some number of
 * integers following the below rules:
 *
 * - The chosen integers have to be in the range [1, n].
 *
 * - Each integer can be chosen at most once.
 *
 * - The chosen integers should not be in the array banned.
 *
 * - The sum of the chosen integers should not exceed maxSum.
 *
 * Return the maximum number of integers you can choose following the mentioned rules.
 *
 * Example 1:
 *
 * Input: banned = [1,6,5], n = 5, maxSum = 6
 * Output: 2
 * Explanation: You can choose the integers 2 and 4.
 * 2 and 4 are from the range [1, 5], both did not appear in banned, and their sum is 6, which did not
 * exceed maxSum.
 *
 * Example 2:
 *
 * Input: banned = [1,2,3,4,5,6,7], n = 8, maxSum = 1
 * Output: 0
 * Explanation: You cannot choose any integer while following the mentioned conditions.
 *
 * Example 3:
 *
 * Input: banned = [11], n = 7, maxSum = 50
 * Output: 7
 * Explanation: You can choose the integers 1, 2, 3, 4, 5, 6, and 7.
 * They are from the range [1, 7], all did not appear in banned, and their sum is 28, which did not exceed
 * maxSum.
 *
 * Constraints:
 *
 * - 1 <= banned.length <= 10^4
 *
 * - 1 <= banned[i], n <= 10^4
 *
 * - 1 <= maxSum <= 10^9
 */
public class Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2 {

    public int maxCount(int[] banned, int n, int maxSum) {
        Arrays.sort(banned);

        int bannedIdx = 0, count = 0;

        // Check each number from 1 to n while sum is valid
        for (int num = 1; num <= n && maxSum >= 0; num++) {
            // Skip if current number is in banned array
            if (bannedIdx < banned.length && banned[bannedIdx] == num) {
                // Handle duplicate banned numbers
                while (bannedIdx < banned.length && banned[bannedIdx] == num) {
                    bannedIdx++;
                }
            } else {
                // Include current number if possible
                maxSum -= num;
                if (maxSum >= 0) {
                    count++;
                }
            }
        }
        return count;
    }
}
