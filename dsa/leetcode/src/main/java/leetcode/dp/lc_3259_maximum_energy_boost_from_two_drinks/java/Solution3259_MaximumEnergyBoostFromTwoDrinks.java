package leetcode.dp.lc_3259_maximum_energy_boost_from_two_drinks.java;

// Problem: Maximum Energy Boost From Two Drinks
// Approach 1/1: DP || O(1) space
// Source: https://leetcode.com/problems/maximum-energy-boost-from-two-drinks/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3259 - Maximum Energy Boost From Two Drinks (Medium)
 *
 * You are given two integer arrays energyDrinkA and energyDrinkB of the same length n by a futuristic
 * sports scientist. These arrays represent the energy boosts per hour provided by two different energy
 * drinks, A and B, respectively.
 *
 * You want to maximize your total energy boost by drinking one energy drink per hour. However, if you want
 * to switch from consuming one energy drink to the other, you need to wait for one hour to cleanse your
 * system (meaning you won't get any energy boost in that hour).
 *
 * Return the maximum total energy boost you can gain in the next n hours.
 *
 * Note that you can start consuming either of the two energy drinks.
 *
 * Example 1:
 *
 * Input: energyDrinkA = [1,3,1], energyDrinkB = [3,1,1]
 *
 * Output: 5
 *
 * Explanation:
 *
 * To gain an energy boost of 5, drink only the energy drink A (or only B).
 *
 * Example 2:
 *
 * Input: energyDrinkA = [4,1,1], energyDrinkB = [1,1,3]
 *
 * Output: 7
 *
 * Explanation:
 *
 * To gain an energy boost of 7:
 *
 * - Drink the energy drink A for the first hour.
 *
 * - Switch to the energy drink B and we lose the energy boost of the second hour.
 *
 * - Gain the energy boost of the drink B in the third hour.
 *
 * Constraints:
 *
 * - n == energyDrinkA.length == energyDrinkB.length
 *
 * - 3 <= n <= 10^5
 *
 * - 1 <= energyDrinkA[i], energyDrinkB[i] <= 10^5
 */
public class Solution3259_MaximumEnergyBoostFromTwoDrinks {
    private long[][] dp;

    private long f(int[] A, int[] B, int i, int curr) {
        if (i >= A.length) return 0;
        if (dp[i][curr] != -1) return dp[i][curr];

        long ans = 0;
        if (curr == 1) {
            ans = Math.max(A[i] + f(A, B, i + 1, curr), f(A, B, i + 1, 1 - curr));
        } else {
            ans = Math.max(B[i] + f(A, B, i + 1, curr), f(A, B, i + 1, 1 - curr));
        }

        return dp[i][curr] = ans;
    }

    public long maxEnergyBoost(int[] energyDrinkA, int[] energyDrinkB) {
        int n = energyDrinkA.length;
        dp = new long[n][2];
        for (long[] row : dp) {
            Arrays.fill(row, -1);
        }
        return Math.max(f(energyDrinkA, energyDrinkB, 0, 1), f(energyDrinkA, energyDrinkB, 0, 0));
    }
}
