package leetcode.dp.lc_3259_maximum_energy_boost_from_two_drinks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3259_MaximumEnergyBoostFromTwoDrinks}.
 * Problem: Maximum Energy Boost From Two Drinks - https://leetcode.com/problems/maximum-energy-boost-from-two-drinks/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3259_MaximumEnergyBoostFromTwoDrinksTest {

    private final Solution3259_MaximumEnergyBoostFromTwoDrinks solution = new Solution3259_MaximumEnergyBoostFromTwoDrinks();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  energyDrinkA = [1,3,1], energyDrinkB = [3,1,1]
        // Output: 5
        int[] energyDrinkA = new int[]{1, 3, 1};
        int[] energyDrinkB = new int[]{3, 1, 1};
        long expected = 5L;

        long actual = solution.maxEnergyBoost(energyDrinkA, energyDrinkB);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  energyDrinkA = [4,1,1], energyDrinkB = [1,1,3]
        // Output: 7
        int[] energyDrinkA = new int[]{4, 1, 1};
        int[] energyDrinkB = new int[]{1, 1, 3};
        long expected = 7L;

        long actual = solution.maxEnergyBoost(energyDrinkA, energyDrinkB);

        assertEquals(expected, actual);
    }
}
