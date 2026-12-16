package leetcode.arrays.lc_0822_card_flipping_game.java;

// Problem: Card Flipping Game
// Approach 2/2: Card Flipping Game | Simulation
// Source: https://leetcode.com/problems/card-flipping-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #822 - Card Flipping Game (Medium)
 *
 * You are given two 0-indexed integer arrays fronts and backs of length n, where the i^th card has the
 * positive integer fronts[i] printed on the front and backs[i] printed on the back. Initially, each card is
 * placed on a table such that the front number is facing up and the other is facing down. You may flip over
 * any number of cards (possibly zero).
 *
 * After flipping the cards, an integer is considered good if it is facing down on some card and not facing
 * up on any card.
 *
 * Return the minimum possible good integer after flipping the cards. If there are no good integers, return 0.
 *
 * Example 1:
 *
 * Input: fronts = [1,2,4,4,7], backs = [1,3,4,1,3]
 * Output: 2
 * Explanation:
 * If we flip the second card, the face up numbers are [1,3,4,4,7] and the face down are [1,2,4,1,3].
 * 2 is the minimum good integer as it appears facing down but not facing up.
 * It can be shown that 2 is the minimum possible good integer obtainable after flipping some cards.
 *
 * Example 2:
 *
 * Input: fronts = [1], backs = [1]
 * Output: 0
 * Explanation:
 * There are no good integers no matter how we flip the cards, so we return 0.
 *
 * Constraints:
 *
 * - n == fronts.length == backs.length
 *
 * - 1 <= n <= 1000
 *
 * - 1 <= fronts[i], backs[i] <= 2000
 */
public class Solution0822_CardFlippingGame_Approach2 {
    public int flipgame(int[] fronts, int[] backs) {
        int m = fronts.length;
        boolean[] map = new boolean[2001];

        for (int i = 0; i < m; i++) {
            int f = fronts[i], g = backs[i];

            if (f == g) map[f] = true;
        } 

        int mn = 2001;

        for (int i = 0; i < m; i++) {
            int f = fronts[i], g = backs[i];

            if (!map[f]) if (f < mn) mn = f;
            if (!map[g]) if (g < mn) mn = g;
        } 

        return mn == 2001 ? 0 : mn;
    }
}
