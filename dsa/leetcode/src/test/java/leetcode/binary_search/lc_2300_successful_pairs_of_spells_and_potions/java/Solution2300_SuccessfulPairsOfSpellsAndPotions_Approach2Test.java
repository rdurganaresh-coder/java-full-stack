package leetcode.binary_search.lc_2300_successful_pairs_of_spells_and_potions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2}.
 * Problem: Successful Pairs of Spells and Potions - https://leetcode.com/problems/successful-pairs-of-spells-and-potions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2Test {

    private final Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2 solution = new Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  spells = [5,1,3], potions = [1,2,3,4,5], success = 7
        // Output: [4,0,3]
        int[] spells = new int[]{5, 1, 3};
        int[] potions = new int[]{1, 2, 3, 4, 5};
        long success = 7L;
        int[] expected = new int[]{4, 0, 3};

        int[] actual = solution.successfulPairs(spells, potions, success);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  spells = [3,1,2], potions = [8,5,8], success = 16
        // Output: [2,0,2]
        int[] spells = new int[]{3, 1, 2};
        int[] potions = new int[]{8, 5, 8};
        long success = 16L;
        int[] expected = new int[]{2, 0, 2};

        int[] actual = solution.successfulPairs(spells, potions, success);

        assertArrayEquals(expected, actual);
    }
}
