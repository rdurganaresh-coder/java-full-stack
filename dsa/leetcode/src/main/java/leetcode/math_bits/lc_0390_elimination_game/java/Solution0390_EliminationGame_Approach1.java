package leetcode.math_bits.lc_0390_elimination_game.java;

// Problem: Elimination Game
// Approach 1/2: 🚀 1ms/100% Java O(log n) time, O(1) space, fast, short, well explained with optimizations
// Source: https://leetcode.com/problems/elimination-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #390 - Elimination Game (Medium)
 *
 * You have a list arr of all integers in the range [1, n] sorted in a strictly increasing order. Apply the
 * following algorithm on arr:
 *
 * - Starting from left to right, remove the first number and every other number afterward until you reach
 * the end of the list.
 *
 * - Repeat the previous step again, but this time from right to left, remove the rightmost number and every
 * other number from the remaining numbers.
 *
 * - Keep repeating the steps again, alternating left to right and right to left, until a single number remains.
 *
 * Given the integer n, return the last number that remains in arr.
 *
 * Example 1:
 *
 * Input: n = 9
 * Output: 6
 * Explanation:
 * arr = [1, 2, 3, 4, 5, 6, 7, 8, 9]
 * arr = [2, 4, 6, 8]
 * arr = [2, 6]
 * arr = [6]
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 */
public class Solution0390_EliminationGame_Approach1 {

    public int lastRemaining(int n) {
        int passes = 0; // the number of passes begun/completed
        int count = n;  // the count of retained values
        int gap = 1;    // the difference between successive retained values
        int first = 1;  // the first retained value
        while (count > 1) {
            passes++; // increment -> the pass we are beginning
            // If we are beginning an odd pass, or an even pass with an odd count,
            // then the current first element will be eliminated leaving first + gap
            // as the first element.  Otherwise the first element will remain the same.
            if ((passes & 1) == 1 || (count & 1) == 1) {
                first += gap;
            }
            count >>= 1; // divides by 2, rounding down
            gap <<= 1;   // multiplies by 2
        }
        return first;
    }

}
