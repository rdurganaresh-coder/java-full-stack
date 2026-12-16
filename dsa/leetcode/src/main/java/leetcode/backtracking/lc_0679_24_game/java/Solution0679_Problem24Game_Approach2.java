package leetcode.backtracking.lc_0679_24_game.java;

// Problem: 24 Game
// Approach 2/3: Easy Solution || Example Walkthrough
// Source: https://leetcode.com/problems/24-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #679 - 24 Game (Hard)
 *
 * You are given an integer array cards of length 4. You have four cards, each containing a number in the
 * range [1, 9]. You should arrange the numbers on these cards in a mathematical expression using the
 * operators ['+', '-', '*', '/'] and the parentheses '(' and ')' to get the value 24.
 *
 * You are restricted with the following rules:
 *
 * - The division operator '/' represents real division, not integer division.
 *
 * - For example, 4 / (1 - 2 / 3) = 4 / (1 / 3) = 12.
 *
 * - Every operation done is between two numbers. In particular, we cannot use '-' as a unary operator.
 *
 * - For example, if cards = [1, 1, 1, 1], the expression "-1 - 1 - 1 - 1" is not allowed.
 *
 * - You cannot concatenate numbers together
 *
 * - For example, if cards = [1, 2, 1, 2], the expression "12 + 12" is not valid.
 *
 * Return true if you can get such expression that evaluates to 24, and false otherwise.
 *
 * Example 1:
 *
 * Input: cards = [4,1,8,7]
 * Output: true
 * Explanation: (8-4) * (7-1) = 24
 *
 * Example 2:
 *
 * Input: cards = [1,2,1,2]
 * Output: false
 *
 * Constraints:
 *
 * - cards.length == 4
 *
 * - 1 <= cards[i] <= 9
 */
public class Solution0679_Problem24Game_Approach2 {
    public boolean judgePoint24(int[] cards) {
        List<Double> nums = new ArrayList<>();
        for (int card : cards) nums.add((double) card);
        return solve(nums);
    }

    private boolean solve(List<Double> nums) {
        if (nums.size() == 1) {
            return Math.abs(nums.get(0) - 24.0) < 1e-6;
        }

        int n = nums.size();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                List<Double> next = new ArrayList<>();
                for (int k = 0; k < n; k++) {
                    if (k != i && k != j) next.add(nums.get(k));
                }

                double a = nums.get(i), b = nums.get(j);
                List<Double> results = new ArrayList<>();
                results.add(a + b);
                results.add(a - b);
                results.add(b - a);
                results.add(a * b);
                if (Math.abs(b) > 1e-6) results.add(a / b);
                if (Math.abs(a) > 1e-6) results.add(b / a);

                for (double val : results) {
                    next.add(val);
                    if (solve(next)) return true;
                    next.remove(next.size() - 1);
                }
            }
        }
        return false;
    }
}
