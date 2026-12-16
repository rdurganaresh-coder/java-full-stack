package leetcode.dp.lc_0486_predict_the_winner.java;

// Problem: Predict the Winner
// Approach 3/3:  Pure Backtracking  🔥| OR for P1, AND for P2 ✅
// Source: https://leetcode.com/problems/predict-the-winner/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #486 - Predict the Winner (Medium)
 *
 * You are given an integer array nums.
 *
 * Two players are playing a game with this array: Player 1 and Player 2.
 *
 * Player 1 and Player 2 take turns, with Player 1 starting first. Both players start the game with a score of 0.
 *
 * At each turn, the current player takes the number at either end of the array (i.e., nums[0] or
 * nums[nums.length - 1]), removing it from the array and adding it to their own score. The game ends when
 * there are no more elements in the array.
 *
 * Return true if Player 1's final score is greater than or equal to Player 2's final score, and false otherwise.
 *
 * Note that a tie counts as a win for Player 1. You may assume that both players play optimally.
 *
 * Example 1:
 *
 * Input: nums = [1,5,2]
 *
 * Output: false
 *
 * Explanation:
 *
 * - Player 1 must open by taking either 1 or 2, and both choices lead to the same result.
 *
 * - If Player 1 takes 1, the array becomes [5,2]. Player 2 takes 5, leaving 2 for Player 1.
 *
 * - If Player 1 takes 2, the array becomes [1,5]. Player 2 takes 5, leaving 1 for Player 1.
 *
 * - Either way, Player 1 finishes with 1 + 2 = 3 and Player 2 finishes with 5. Player 1 can never win, so
 * return false.
 *
 * Example 2:
 *
 * Input: nums = [1,5,233,7]
 *
 * Output: true
 *
 * Explanation:
 *
 * - Player 1 first takes 1, leaving [5,233,7]. Player 2 must then choose between 5 and 7, and no matter
 * which number Player 2 chooses, Player 1 can take 233 on the next turn.
 *
 * - Player 1 finishes with a higher score (234) than Player 2 (12), so return true.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 20
 *
 * - 0 <= nums[i] <= 10^7
 */
public class Solution0486_PredictTheWinner_Approach3 {
    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        return bt(0, 0, 0, 0, n - 1, nums);
    }

    private boolean bt(int turn, int p1Score, int p2Score,
                       int left, int right, int[] nums) {

        if(left > right)
            return p1Score >= p2Score;

        if((turn & 1) == 0){
            return bt(turn ^ 1, p1Score + nums[left], p2Score,
                      left + 1, right, nums)
                || bt(turn ^ 1, p1Score + nums[right], p2Score,
                      left, right - 1, nums);
        }

        return bt(turn ^ 1, p1Score, p2Score + nums[left],
                  left + 1, right, nums)
            && bt(turn ^ 1, p1Score, p2Score + nums[right],
                  left, right - 1, nums);
    }
}
