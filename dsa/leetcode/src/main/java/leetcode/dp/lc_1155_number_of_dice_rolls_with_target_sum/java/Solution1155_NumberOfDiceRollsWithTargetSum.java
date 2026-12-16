package leetcode.dp.lc_1155_number_of_dice_rolls_with_target_sum.java;

// Problem: Number of Dice Rolls With Target Sum
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/

import java.util.*;

/*        Top Down Method
-----------------------------------*/
/**
 * [PROBLEM STATEMENT]
 * #1155 - Number of Dice Rolls With Target Sum (Medium)
 *
 * You have n dice, and each dice has k faces numbered from 1 to k.
 *
 * Given three integers n, k, and target, return the number of possible ways (out of the k^n total ways) to
 * roll the dice, so the sum of the face-up numbers equals target. Since the answer may be too large, return
 * it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 1, k = 6, target = 3
 * Output: 1
 * Explanation: You throw one die with 6 faces.
 * There is only one way to get a sum of 3.
 *
 * Example 2:
 *
 * Input: n = 2, k = 6, target = 7
 * Output: 6
 * Explanation: You throw two dice, each with 6 faces.
 * There are 6 ways to get a sum of 7: 1+6, 2+5, 3+4, 4+3, 5+2, 6+1.
 *
 * Example 3:
 *
 * Input: n = 30, k = 30, target = 500
 * Output: 222616187
 * Explanation: The answer must be returned modulo 10^9 + 7.
 *
 * Constraints:
 *
 * - 1 <= n, k <= 30
 *
 * - 1 <= target <= 1000
 */
public class Solution1155_NumberOfDiceRollsWithTargetSum {
    int MOD = (int)1e9 + 7;
    Map<String, Integer> memo;

    public int numRollsToTarget(int n, int k, int target) {
        memo = new HashMap<>();
        return count(n, k, target);
    }
    
    private int count(int n, int k, int target){
        String currState = n + "," + target;
        if(n == 0)
            return (target == 0)? 1: 0;
        if(memo.containsKey(currState))
            return memo.get(currState);

        int res = 0;
        for(int val = 1; val < k + 1; val++)
            res = (res + count(n - 1, k, target - val)) % MOD;
        memo.put(currState, res);
        return res;    
    }
}

/*           Bottom Up Method
-----------------------------------------*/
class Solution {
    public int numRollsToTarget(int n, int k, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        int MOD = (int) 1e9 + 7;

        for(int dice = 0; dice < n; dice++){
            int[] next_dp = new int[target + 1];

            for(int val = 1; val < k + 1; val++){
                for(int total = val; total < target + 1; total++){
                    next_dp[total] = (next_dp[total] + dp[total - val]) % MOD;
                }
            }
            dp = next_dp;
        }
        return dp[target];
    }
}
