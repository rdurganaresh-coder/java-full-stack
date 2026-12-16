package leetcode.dp.lc_0473_matchsticks_to_square.java;

// Problem: Matchsticks to Square
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/matchsticks-to-square/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #473 - Matchsticks to Square (Medium)
 *
 * You are given an integer array matchsticks where matchsticks[i] is the length of the i^th matchstick. You
 * want to use all the matchsticks to make one square. You should not break any stick, but you can link them
 * up, and each matchstick must be used exactly one time.
 *
 * Return true if you can make this square and false otherwise.
 *
 * Example 1:
 *
 * Input: matchsticks = [1,1,2,2,2]
 * Output: true
 * Explanation: You can form a square with length 2, one side of the square came two sticks with length 1.
 *
 * Example 2:
 *
 * Input: matchsticks = [3,3,3,3,4]
 * Output: false
 * Explanation: You cannot find a way to form a square with all the matchsticks.
 *
 * Constraints:
 *
 * - 1 <= matchsticks.length <= 15
 *
 * - 1 <= matchsticks[i] <= 10^8
 */
public class Solution0473_MatchsticksToSquare_Approach3 {
    boolean[] used;
    public boolean makesquare(int[] matchsticks) {
        used = new boolean[matchsticks.length];
        int total = 0;
        for (int n : matchsticks) {
            total += n;
        }
        //Check if total of all the sides is divisible by 4 or not
        if (total % 4 != 0) return false;
        int side = total / 4;

        return helper(matchsticks, side, 0, 0, 4);
    }

    boolean helper(int[] matchsticks, int targetSide, int currentSum, int index, int sides) {
        //if all the sides are matching the target side length then we found a solution
        if (sides == 0)
            return true;
        //Check if current side is equal to targetSide , that means we found another side
        if (currentSum == targetSide) {
            return helper(matchsticks, targetSide, 0, 0, sides - 1);
        }

        for (int i = index; i < matchsticks.length; i++) {
            //Only use matchsticks which are not used and which doesn't increase the current side more than target side
            if (!used[i] && currentSum + matchsticks[i] <= targetSide) {
                used[i] = true;
                boolean found = helper(matchsticks, targetSide, currentSum + matchsticks[i], i + 1, sides);
                if (found) {
                    return true;
                }
                used[i] = false;
            }
        }
        return false;
    }


}
