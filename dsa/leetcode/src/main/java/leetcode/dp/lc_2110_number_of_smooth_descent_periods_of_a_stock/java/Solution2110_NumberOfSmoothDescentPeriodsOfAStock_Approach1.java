package leetcode.dp.lc_2110_number_of_smooth_descent_periods_of_a_stock.java;

// Problem: Number of Smooth Descent Periods of a Stock
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2110 - Number of Smooth Descent Periods of a Stock (Medium)
 *
 * You are given an integer array prices representing the daily price history of a stock, where prices[i] is
 * the stock price on the i^th day.
 *
 * A smooth descent period of a stock consists of one or more contiguous days such that the price on each
 * day is lower than the price on the preceding day by exactly 1. The first day of the period is exempted
 * from this rule.
 *
 * Return the number of smooth descent periods.
 *
 * Example 1:
 *
 * Input: prices = [3,2,1,4]
 * Output: 7
 * Explanation: There are 7 smooth descent periods:
 * [3], [2], [1], [4], [3,2], [2,1], and [3,2,1]
 * Note that a period with one day is a smooth descent period by the definition.
 *
 * Example 2:
 *
 * Input: prices = [8,6,7,7]
 * Output: 4
 * Explanation: There are 4 smooth descent periods: [8], [6], [7], and [7]
 * Note that [8,6] is not a smooth descent period as 8 - 6 != 1.
 *
 * Example 3:
 *
 * Input: prices = [1]
 * Output: 1
 * Explanation: There is 1 smooth descent period: [1]
 *
 * Constraints:
 *
 * - 1 <= prices.length <= 10^5
 *
 * - 1 <= prices[i] <= 10^5
 */
public class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1 {

    public long getDescentPeriods(int[] prices) {
        int n = prices.length;
        long res = 1; // total number of smooth descending periods, initial value is dp[0]
        int prev = 1; // total number of smooth descending periods ending with the previous element, initial value is dp[0]
        // traverse the array starting from 1, and update prev and the total res according to the recurrence relation
        for (int i = 1; i < n; ++i) {
            if (prices[i] == prices[i - 1] - 1) {
                ++prev;
            } else {
                prev = 1;
            }
            res += prev;
        }
        return res;
    }
}
