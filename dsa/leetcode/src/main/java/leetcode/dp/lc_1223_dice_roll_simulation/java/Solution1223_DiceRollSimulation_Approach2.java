package leetcode.dp.lc_1223_dice_roll_simulation.java;

// Problem: Dice Roll Simulation
// Approach 2/3: Java Solution using memoization
// Source: https://leetcode.com/problems/dice-roll-simulation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1223 - Dice Roll Simulation (Hard)
 *
 * A die simulator generates a random number from 1 to 6 for each roll. You introduced a constraint to the
 * generator such that it cannot roll the number i more than rollMax[i] (1-indexed) consecutive times.
 *
 * Given an array of integers rollMax and an integer n, return the number of distinct sequences that can be
 * obtained with exact n rolls. Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Two sequences are considered different if at least one element differs from each other.
 *
 * Example 1:
 *
 * Input: n = 2, rollMax = [1,1,2,2,2,3]
 * Output: 34
 * Explanation: There will be 2 rolls of die, if there are no constraints on the die, there are 6 * 6 = 36
 * possible combinations. In this case, looking at rollMax array, the numbers 1 and 2 appear at most once
 * consecutively, therefore sequences (1,1) and (2,2) cannot occur, so the final answer is 36-2 = 34.
 *
 * Example 2:
 *
 * Input: n = 2, rollMax = [1,1,1,1,1,1]
 * Output: 30
 *
 * Example 3:
 *
 * Input: n = 3, rollMax = [1,1,1,2,2,3]
 * Output: 181
 *
 * Constraints:
 *
 * - 1 <= n <= 5000
 *
 * - rollMax.length == 6
 *
 * - 1 <= rollMax[i] <= 15
 */
public class Solution1223_DiceRollSimulation_Approach2 {
    int mod;
    long[][][] dp;
    public long getTotalWays(int rem, int[] rollMax, int prev, int streak) {
        if(rem == 0) {
            return 1;
        }

        if(dp[rem][prev][streak] != -1){
            return dp[rem][prev][streak];
        }

        long total = 0;
        for(int i = 1; i <= 6; i++) {
            if(prev == i) {
                if(rollMax[i-1] >= (streak+1)) {
                    total += (getTotalWays(rem-1, rollMax, prev, streak+1) % mod);
                    total = total % mod;
                }
            }
            else{
                total += (getTotalWays(rem-1, rollMax, i, 1) % mod);
                total = total % mod;
            }
        }
        dp[rem][prev][streak] = total;
        return dp[rem][prev][streak];
    }
    public int dieSimulator(int n, int[] rollMax) {
        mod = 1_000_000_007;
        dp = new long[n+1][7][16];
        for(int i = 0; i <= n; i++){
            for(int j = 0; j < 7; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return (int)getTotalWays(n, rollMax, 0, 0)%mod;
    }
}
