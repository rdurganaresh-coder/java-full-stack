package leetcode.dp.lc_1049_last_stone_weight_ii.java;

// Problem: Last Stone Weight II
// Approach 1/2: 🚀Last Stone Weight II | Recursion → Memoization → Tabulation | 0/1 Knapsack
// Source: https://leetcode.com/problems/last-stone-weight-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1049 - Last Stone Weight II (Medium)
 *
 * You are given an array of integers stones where stones[i] is the weight of the i^th stone.
 *
 * We are playing a game with the stones. On each turn, we choose any two stones and smash them together.
 * Suppose the stones have weights x and y with x <= y. The result of this smash is:
 *
 * - If x == y, both stones are destroyed, and
 *
 * - If x != y, the stone of weight x is destroyed, and the stone of weight y has new weight y - x.
 *
 * At the end of the game, there is at most one stone left.
 *
 * Return the smallest possible weight of the left stone. If there are no stones left, return 0.
 *
 * Example 1:
 *
 * Input: stones = [2,7,4,1,8,1]
 * Output: 1
 * Explanation:
 * We can combine 2 and 4 to get 2, so the array converts to [2,7,1,8,1] then,
 * we can combine 7 and 8 to get 1, so the array converts to [2,1,1,1] then,
 * we can combine 2 and 1 to get 1, so the array converts to [1,1,1] then,
 * we can combine 1 and 1 to get 0, so the array converts to [1], then that's the optimal value.
 *
 * Example 2:
 *
 * Input: stones = [31,26,33,21,40]
 * Output: 5
 *
 * Constraints:
 *
 * - 1 <= stones.length <= 30
 *
 * - 1 <= stones[i] <= 100
 */
public class Solution1049_LastStoneWeightIi_Approach1 {

    private int help(int i, int target, int[] stones) {

        // Base case
        if (i == 0) {
            if (stones[0] <= target)
                return stones[0];

            return 0;
        }

        // Do not take the current stone
        int notTake = help(i - 1, target, stones);

        // Take the current stone
        int take = 0;

        if (stones[i] <= target) {
            take = stones[i]
                 + help(i - 1, target - stones[i], stones);
        }

        return Math.max(take, notTake);
    }

    public int lastStoneWeightII(int[] stones) {

        int total = 0;

        for (int stone : stones) {
            total += stone;
        }

        int target = total / 2;

        int s1 = help(stones.length - 1, target, stones);

        return total - 2 * s1;
    }
}
