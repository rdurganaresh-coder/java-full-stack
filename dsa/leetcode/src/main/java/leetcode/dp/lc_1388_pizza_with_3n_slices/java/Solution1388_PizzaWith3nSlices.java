package leetcode.dp.lc_1388_pizza_with_3n_slices.java;

// Problem: Pizza With 3n Slices
// Approach 1/1: DP on Prefix + Selection Count || Similar Problems
// Source: https://leetcode.com/problems/pizza-with-3n-slices/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1388 - Pizza With 3n Slices (Hard)
 *
 * There is a pizza with 3n slices of varying size, you and your friends will take slices of pizza as follows:
 *
 * - You will pick any pizza slice.
 *
 * - Your friend Alice will pick the next slice in the anti-clockwise direction of your pick.
 *
 * - Your friend Bob will pick the next slice in the clockwise direction of your pick.
 *
 * - Repeat until there are no more slices of pizzas.
 *
 * Given an integer array slices that represent the sizes of the pizza slices in a clockwise direction,
 * return the maximum possible sum of slice sizes that you can pick.
 *
 * Example 1:
 *
 * Input: slices = [1,2,3,4,5,6]
 * Output: 10
 * Explanation: Pick pizza slice of size 4, Alice and Bob will pick slices with size 3 and 5 respectively.
 * Then Pick slices with size 6, finally Alice and Bob will pick slice of size 2 and 1 respectively. Total =
 * 4 + 6.
 *
 * Example 2:
 *
 * Input: slices = [8,9,8,6,1,1]
 * Output: 16
 * Explanation: Pick pizza slice of size 8 in each turn. If you pick slice with size 9 your partners will
 * pick slices of size 8.
 *
 * Constraints:
 *
 * - 3 * n == slices.length
 *
 * - 1 <= slices.length <= 500
 *
 * - 1 <= slices[i] <= 1000
 */
public class Solution1388_PizzaWith3nSlices {
    public int maxSizeSlices(int[] slices) {
        int n = slices.length, k = n / 3;

        int[] slice1 = Arrays.copyOfRange(slices, 0, n - 1);
        int[] slice2 = Arrays.copyOfRange(slices, 1, n);

        return Math.max(helper(slice1, k), helper(slice2, k));
    }

    private int helper(int[] slices, int k) {
        int n = slices.length;
        int[][] dp = new int[k + 1][n + 1];

        for (int i = 0; i <= k; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE / 2);
        }

        dp[0][0] = 0;
        for (int j = 1; j <= n; j++) {
            dp[0][j] = 0;
        }

        for (int i = 1; i <= k; i++) {
            for (int j = 1; j <= n; j++) {

                if (i == 1) {
                    dp[i][j] = Math.max(dp[i][j - 1], slices[j - 1]);
                } else {
                    int take = slices[j - 1] + (j > 1 ? dp[i - 1][j - 2] : 0);
                    dp[i][j] = Math.max(dp[i][j - 1], take);
                }
            }
        }

        return dp[k][n];
    }
}
