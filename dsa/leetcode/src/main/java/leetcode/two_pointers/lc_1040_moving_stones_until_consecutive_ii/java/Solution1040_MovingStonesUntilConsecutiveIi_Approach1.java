package leetcode.two_pointers.lc_1040_moving_stones_until_consecutive_ii.java;

// Problem: Moving Stones Until Consecutive II
// Approach 1/2: Simple Java Solution || Easy To Understand
// Source: https://leetcode.com/problems/moving-stones-until-consecutive-ii/

import java.util.*;

import java.util.Arrays;

/**
 * [PROBLEM STATEMENT]
 * #1040 - Moving Stones Until Consecutive II (Medium)
 *
 * There are some stones in different positions on the X-axis. You are given an integer array stones, the
 * positions of the stones.
 *
 * Call a stone an endpoint stone if it has the smallest or largest position. In one move, you pick up an
 * endpoint stone and move it to an unoccupied position so that it is no longer an endpoint stone.
 *
 * - In particular, if the stones are at say, stones = [1,2,5], you cannot move the endpoint stone at
 * position 5, since moving it to any position (such as 0, or 3) will still keep that stone as an endpoint
 * stone.
 *
 * The game ends when you cannot make any more moves (i.e., the stones are in three consecutive positions).
 *
 * Return an integer array answer of length 2 where:
 *
 * - answer[0] is the minimum number of moves you can play, and
 *
 * - answer[1] is the maximum number of moves you can play.
 *
 * Example 1:
 *
 * Input: stones = [7,4,9]
 * Output: [1,2]
 * Explanation: We can move 4 -> 8 for one move to finish the game.
 * Or, we can move 9 -> 5, 4 -> 6 for two moves to finish the game.
 *
 * Example 2:
 *
 * Input: stones = [6,5,4,3,10]
 * Output: [2,3]
 * Explanation: We can move 3 -> 8 then 10 -> 7 to finish the game.
 * Or, we can move 3 -> 7, 4 -> 8, 5 -> 9 to finish the game.
 * Notice we cannot move 10 -> 2 to finish the game, because that would be an illegal move.
 *
 * Constraints:
 *
 * - 3 <= stones.length <= 10^4
 *
 * - 1 <= stones[i] <= 10^9
 *
 * - All the values of stones are unique.
 */
public class Solution1040_MovingStonesUntilConsecutiveIi_Approach1 {
    public int[] numMovesStonesII(int[] stones) {
        Arrays.sort(stones);
        int n = stones.length;
        int maxMove = Math.max(stones[n - 1] - stones[1] + 1 - (n - 1),
                               stones[n - 2] - stones[0] + 1 - (n - 1));

        int minMove = n;
        int i = 0;

        for (int j = 0; j < n; ++j) {
            // Expand window [i, j]
            while (stones[j] - stones[i] + 1 > n) i++;
            int alreadyPlaced = j - i + 1;

            // Special case: one gap (like [1,2,3,4,6])
            if (alreadyPlaced == n - 1 && stones[j] - stones[i] + 1 == n - 1)
                minMove = Math.min(minMove, 2);
            else
                minMove = Math.min(minMove, n - alreadyPlaced);
        }

        return new int[]{minMove, maxMove};
    }
}
