package leetcode.dp.lc_1434_number_of_ways_to_wear_different_hats_to_each_other.java;

// Problem: Number of Ways to Wear Different Hats to Each Other
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1434 - Number of Ways to Wear Different Hats to Each Other (Hard)
 *
 * There are n people and 40 types of hats labeled from 1 to 40.
 *
 * Given a 2D integer array hats, where hats[i] is a list of all hats preferred by the i^th person.
 *
 * Return the number of ways that n people can wear different hats from each other.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: hats = [[3,4],[4,5],[5]]
 * Output: 1
 * Explanation: There is only one way to choose hats given the conditions.
 * First person chooses hat 3, Second person chooses hat 4 and last one hat 5.
 *
 * Example 2:
 *
 * Input: hats = [[3,5,1],[3,5]]
 * Output: 4
 * Explanation: There are 4 ways to choose hats:
 * (3,5), (5,3), (1,3) and (1,5)
 *
 * Example 3:
 *
 * Input: hats = [[1,2,3,4],[1,2,3,4],[1,2,3,4],[1,2,3,4]]
 * Output: 24
 * Explanation: Each person can choose hats labeled from 1 to 4.
 * Number of Permutations of (1,2,3,4) = 24.
 *
 * Constraints:
 *
 * - n == hats.length
 *
 * - 1 <= n <= 10
 *
 * - 1 <= hats[i].length <= 40
 *
 * - 1 <= hats[i][j] <= 40
 *
 * - hats[i] contains a list of unique integers.
 */
public class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1 {
    int[][] memo;
    int done;
    int n;
    int MOD = 1000000007;
    Map<Integer, ArrayList<Integer>> hatsToPeople;
    
    public int numberWays(List<List<Integer>> hats) {
        n = hats.size();
        
        hatsToPeople = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int hat: hats.get(i)) {
                if (!hatsToPeople.containsKey(hat)) {
                    hatsToPeople.put(hat, new ArrayList<>());
                }
                
                hatsToPeople.get(hat).add(i);
            }
        }
        
        done = (int) Math.pow(2, n) - 1;
        memo = new int[41][done];
        
        for (int i = 0; i < memo.length; i++) {
            for (int j = 0; j < memo[i].length; j++) {
                memo[i][j] = -1;
            }
        }
        
        return dp(1, 0);
    }
    
    private int dp(int hat, int mask) {
        if (mask == done) {
            return 1;
        }
        
        if (hat > 40) {
            return 0;
        }
        
        if (memo[hat][mask] != -1) {
            return memo[hat][mask];
        }
        
        int ans = dp(hat + 1, mask);
        
        if (hatsToPeople.containsKey(hat)) {
            for (int person: hatsToPeople.get(hat)) {
                if ((mask & (1 << person)) == 0) {
                    ans = (ans + dp(hat + 1, mask | (1 << person))) % MOD;
                }
            }
        }
        
        memo[hat][mask] = ans;
        return ans;
    }
}
