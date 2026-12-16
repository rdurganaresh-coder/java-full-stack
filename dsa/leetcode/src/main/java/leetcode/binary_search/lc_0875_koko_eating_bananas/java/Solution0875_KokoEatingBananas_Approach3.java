package leetcode.binary_search.lc_0875_koko_eating_bananas.java;

// Problem: Koko Eating Bananas
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/koko-eating-bananas/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #875 - Koko Eating Bananas (Medium)
 *
 * Koko loves to eat bananas. There are n piles of bananas, the i^th pile has piles[i] bananas. The guards
 * have gone and will come back in h hours.
 *
 * Koko can decide her bananas-per-hour eating speed of k. Each hour, she chooses some pile of bananas and
 * eats k bananas from that pile. If the pile has less than k bananas, she eats all of them instead and will
 * not eat any more bananas during this hour.
 *
 * Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.
 *
 * Return the minimum integer k such that she can eat all the bananas within h hours.
 *
 * Example 1:
 *
 * Input: piles = [3,6,7,11], h = 8
 *
 * Output: 4
 *
 * Explanation:
 *
 * At a speed of 4 bananas per hour, Koko takes 1, 2, 2, and 3 hours to finish the respective piles,
 * totaling 8 hours.
 *
 * Example 2:
 *
 * Input: piles = [30,11,23,4,20], h = 5
 *
 * Output: 30
 *
 * Explanation:
 *
 * Koko must finish each pile in exactly 1 hour, so her minimum eating speed must be 30 bananas per hour.
 *
 * Example 3:
 *
 * Input: piles = [30,11,23,4,20], h = 6
 *
 * Output: 23
 *
 * Explanation:
 *
 * At a speed of 23 bananas per hour, Koko takes 2 hours for the first pile and 1 hour for each remaining
 * pile, totaling 6 hours.
 *
 * Constraints:
 *
 * - 1 <= piles.length <= 10^4
 *
 * - piles.length <= h <= 10^9
 *
 * - 1 <= piles[i] <= 10^9
 */
public class Solution0875_KokoEatingBananas_Approach3 {

    public int minEatingSpeed(int[] piles, int h) {
        // Initalize the left and right boundaries
        int left = 1, right = 1;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        while (left < right) {
            // Get the middle index between left and right boundary indexes.
            // hourSpent stands for the total hour Koko spends.
            int middle = (left + right) / 2;
            int hourSpent = 0;

            // Iterate over the piles and calculate hourSpent.
            // We increase the hourSpent by ceil(pile / middle)
            for (int pile : piles) {
                hourSpent += Math.ceil((double) pile / middle);
            }

            // Check if middle is a workable speed, and cut the search space by half.
            if (hourSpent <= h) {
                right = middle;
            } else {
                left = middle + 1;
            }
        }

        // Once the left and right boundaries coincide, we find the target value,
        // that is, the minimum workable eating speed.
        return right;
    }
}
