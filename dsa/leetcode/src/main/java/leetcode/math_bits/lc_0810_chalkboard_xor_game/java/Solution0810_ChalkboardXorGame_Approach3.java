package leetcode.math_bits.lc_0810_chalkboard_xor_game.java;

// Problem: Chalkboard XOR Game
// Approach 3/3: 30/7/26 - Brainteaser and Math
// Source: https://leetcode.com/problems/chalkboard-xor-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #810 - Chalkboard XOR Game (Hard)
 *
 * You are given an array of integers nums represents the numbers written on a chalkboard.
 *
 * Alice and Bob take turns erasing exactly one number from the chalkboard, with Alice starting first. If
 * erasing a number causes the bitwise XOR of all the elements of the chalkboard to become 0, then that
 * player loses. The bitwise XOR of one element is that element itself, and the bitwise XOR of no elements
 * is 0.
 *
 * Also, if any player starts their turn with the bitwise XOR of all the elements of the chalkboard equal to
 * 0, then that player wins.
 *
 * Return true if and only if Alice wins the game, assuming both players play optimally.
 *
 * Example 1:
 *
 * Input: nums = [1,1,2]
 * Output: false
 * Explanation:
 * Alice has two choices: erase 1 or erase 2.
 * If she erases 1, the nums array becomes [1, 2]. The bitwise XOR of all the elements of the chalkboard is
 * 1 XOR 2 = 3. Now Bob can remove any element he wants, because Alice will be the one to erase the last
 * element and she will lose.
 * If Alice erases 2 first, now nums become [1, 1]. The bitwise XOR of all the elements of the chalkboard is
 * 1 XOR 1 = 0. Alice will lose.
 *
 * Example 2:
 *
 * Input: nums = [0,1]
 * Output: true
 *
 * Example 3:
 *
 * Input: nums = [1,2,3]
 * Output: true
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 0 <= nums[i] < 2^16
 */
public class Solution0810_ChalkboardXorGame_Approach3 {
    public boolean xorGame(int[] nums) {

        /*
         * Intuition:
         *
         * Let X be the XOR of all the numbers currently on the board.
         *
         * If a player removes a number 'a', the new XOR becomes:
         *
         *      X ^ a
         *
         * A player loses immediately if the new XOR becomes 0.
         * Therefore, the only losing move is removing a number equal to X,
         * because:
         *
         *      X ^ a = 0  =>  a = X
         *
         * ---------------------------------------------------------------
         * Key Observation:
         *
         * Suppose the current XOR is non-zero and the number of remaining
         * elements is even.
         *
         * It is impossible for every move to be losing.
         *
         * If removing every element made the XOR 0, then every element
         * would have to be equal to X.
         *
         * The array would look like:
         *
         *      [X, X, X, ..., X]   (even copies)
         *
         * whose XOR is 0, contradicting the assumption that X != 0.
         *
         * Hence, with an even number of elements and XOR != 0,
         * there is always at least one safe move.
         *
         * ---------------------------------------------------------------
         * Game Theory:
         *
         * Alice starts first.
         *
         * - If the initial XOR is already 0, Alice wins immediately
         *   according to the problem statement.
         *
         * - Otherwise:
         *      Even number of elements:
         *          Alice always has a safe move and hands Bob an odd-sized
         *          board. From then on, Alice always receives an even-sized
         *          board while Bob always receives an odd-sized board.
         *          This parity invariant guarantees Alice can force a win.
         *
         *      Odd number of elements:
         *          Alice starts from the unfavorable parity, allowing Bob
         *          to force the win.
         *
         * Therefore,
         *      Alice wins iff
         *          (initial XOR == 0) OR (number of elements is even).
         */

        int xor = 0;
        for (int num : nums)
            xor ^= num;

        return xor == 0 || nums.length % 2 == 0;
    }
}
