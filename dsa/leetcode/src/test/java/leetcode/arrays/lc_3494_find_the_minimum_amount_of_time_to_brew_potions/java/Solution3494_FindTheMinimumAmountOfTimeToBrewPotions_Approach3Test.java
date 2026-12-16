package leetcode.arrays.lc_3494_find_the_minimum_amount_of_time_to_brew_potions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3}.
 * Problem: Find the Minimum Amount of Time to Brew Potions - https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3Test {

    private final Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3 solution = new Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  skill = [1,5,2,4], mana = [5,1,4,2]
        // Output: 110
        int[] skill = new int[]{1, 5, 2, 4};
        int[] mana = new int[]{5, 1, 4, 2};
        long expected = 110L;

        long actual = solution.minTime(skill, mana);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  skill = [1,1,1], mana = [1,1,1]
        // Output: 5
        int[] skill = new int[]{1, 1, 1};
        int[] mana = new int[]{1, 1, 1};
        long expected = 5L;

        long actual = solution.minTime(skill, mana);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  skill = [1,2,3,4], mana = [1,2]
        // Output: 21
        int[] skill = new int[]{1, 2, 3, 4};
        int[] mana = new int[]{1, 2};
        long expected = 21L;

        long actual = solution.minTime(skill, mana);

        assertEquals(expected, actual);
    }
}
