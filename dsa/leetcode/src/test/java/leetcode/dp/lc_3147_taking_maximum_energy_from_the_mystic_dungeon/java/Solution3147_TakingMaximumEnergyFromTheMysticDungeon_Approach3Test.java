package leetcode.dp.lc_3147_taking_maximum_energy_from_the_mystic_dungeon.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3}.
 * Problem: Taking Maximum Energy From the Mystic Dungeon - https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3Test {

    private final Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3 solution = new Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  energy = [5,2,-10,-5,1], k = 3
        // Output: 3
        int[] energy = new int[]{5, 2, -10, -5, 1};
        int k = 3;
        int expected = 3;

        int actual = solution.maximumEnergy(energy, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  energy = [-2,-3,-1], k = 2
        // Output: -1
        int[] energy = new int[]{-2, -3, -1};
        int k = 2;
        int expected = -1;

        int actual = solution.maximumEnergy(energy, k);

        assertEquals(expected, actual);
    }
}
