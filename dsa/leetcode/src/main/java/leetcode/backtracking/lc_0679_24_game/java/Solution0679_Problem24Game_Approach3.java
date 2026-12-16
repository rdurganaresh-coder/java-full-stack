package leetcode.backtracking.lc_0679_24_game.java;

// Problem: 24 Game
// Approach 3/3: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations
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
public class Solution0679_Problem24Game_Approach3 {
    // We're aiming for 24, and we'll accept answers very close to it (like 23.99999)
    private static final double TARGET = 24.0;
    private static final double EPSILON = 1e-6; // Tiny margin for floating-point errors

    public boolean judgePoint24(int[] cards) {
        // Convert our cards to a list of numbers we can work with
        List<Double> nums = new ArrayList<>();
        for (int card : cards) {
            nums.add((double) card); // Turn each card into a decimal number
        }
        // Start the solving
        return solve(nums);
    }
