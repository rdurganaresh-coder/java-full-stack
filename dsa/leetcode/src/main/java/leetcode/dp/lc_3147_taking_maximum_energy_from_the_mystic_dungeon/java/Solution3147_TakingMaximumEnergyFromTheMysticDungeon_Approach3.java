package leetcode.dp.lc_3147_taking_maximum_energy_from_the_mystic_dungeon.java;

// Problem: Taking Maximum Energy From the Mystic Dungeon
// Approach 3/3: Two Pass
// Source: https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3147 - Taking Maximum Energy From the Mystic Dungeon (Medium)
 *
 * In a mystic dungeon, n magicians are standing in a line. Each magician has an attribute that gives you
 * energy. Some magicians can give you negative energy, which means taking energy from you.
 *
 * You have been cursed in such a way that after absorbing energy from magician i, you will be instantly
 * transported to magician (i + k). This process will be repeated until you reach the magician where (i + k)
 * does not exist.
 *
 * In other words, you will choose a starting point and then teleport with k jumps until you reach the end
 * of the magicians' sequence, absorbing all the energy during the journey.
 *
 * You are given an array energy and an integer k. Return the maximum possible energy you can gain.
 *
 * Note that when you reach a magician, you must take energy from them, whether it is negative or positive
 * energy.
 *
 * Example 1:
 *
 * Input:  energy = [5,2,-10,-5,1], k = 3
 *
 * Output: 3
 *
 * Explanation: We can gain a total energy of 3 by starting from magician 1 absorbing 2 + 1 = 3.
 *
 * Example 2:
 *
 * Input: energy = [-2,-3,-1], k = 2
 *
 * Output: -1
 *
 * Explanation: We can gain a total energy of -1 by starting from magician 2.
 *
 * Constraints:
 *
 * - 1 <= energy.length <= 10^5
 *
 * - -1000 <= energy[i] <= 1000
 *
 * - 1 <= k <= energy.length - 1
 */
public class Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3 {
    public int maximumEnergy(int[] energy, int k) {
        int n = energy.length;
        // Merge energy of every kth magician with its predecessor,
        // starting from the end of the line and moving backwards.
        for (int j = n - k - 1; j >= 0; j--) {
            energy[j] += energy[j + k];
        }
        // Find the maximum energy accumulated after merging energies
        // and traversing through the line of magicians.
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, energy[i]);
        }
        return ans;
    }
}
