package leetcode.dp.lc_1977_number_of_ways_to_separate_numbers.java;

// Problem: Number of Ways to Separate Numbers
// Approach 3/3: 1977. Number of Ways to Separate Numbers
// Source: https://leetcode.com/problems/number-of-ways-to-separate-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1977 - Number of Ways to Separate Numbers (Hard)
 *
 * You wrote down many positive integers in a string called num. However, you realized that you forgot to
 * add commas to separate the different numbers. You remember that the list of integers was non-decreasing
 * and that no integer had leading zeros.
 *
 * Return the number of possible lists of integers that you could have written down to get the string num.
 * Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: num = "327"
 * Output: 2
 * Explanation: You could have written down the numbers:
 * 3, 27
 * 327
 *
 * Example 2:
 *
 * Input: num = "094"
 * Output: 0
 * Explanation: No numbers can have leading zeros and all numbers must be positive.
 *
 * Example 3:
 *
 * Input: num = "0"
 * Output: 0
 * Explanation: No numbers can have leading zeros and all numbers must be positive.
 *
 * Constraints:
 *
 * - 1 <= num.length <= 3500
 *
 * - num consists of digits '0' through '9'.
 */
public class Solution1977_NumberOfWaysToSeparateNumbers_Approach3 {
    static final int MOD_VALUE = 1_000_000_007;

    public int numberOfCombinations(String number) {
        char[] digits = number.toCharArray();
        int length = digits.length;
        int[][] sequenceRank = new int[length][length + 1];
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[1] - b[1]);

        for (int size = 1; size <= length; size++) {
            int distinctCount = 0, previousValue = 0;
            for (int start = 0; start + size <= length; start++) {
                heap.add(new int[]{start, sequenceRank[start][size - 1] * 10 + digits[start + size - 1] - '0'});
            }
            while (!heap.isEmpty()) {
                int[] current = heap.poll();
                if (current[1] != previousValue) distinctCount++;
                sequenceRank[current[0]][size] = distinctCount;
                previousValue = current[1];
            }
        }

        int[][] dp = new int[length][length + 1];

        for (int idx = length - 1; idx >= 0; idx--) {
            if (digits[idx] == '0') continue;

            int remainingLength = length - idx;
            dp[idx][remainingLength] = 1;

            for (int size = remainingLength - 1; size >= 1; size--) {
                dp[idx][size] = dp[idx][size + 1];
                int nextIdx = idx + size;

                if (nextIdx >= length || nextIdx + size > length) continue;

                if (sequenceRank[idx][size] <= sequenceRank[nextIdx][size]) {
                    dp[idx][size] = (dp[idx][size] + dp[nextIdx][size]) % MOD_VALUE;
                } else if (nextIdx + size < length) {
                    dp[idx][size] = (dp[idx][size] + dp[nextIdx][size + 1]) % MOD_VALUE;
                }
            }
            dp[idx][0] = dp[idx][1];
        }

        return dp[0][0];
    }
}
