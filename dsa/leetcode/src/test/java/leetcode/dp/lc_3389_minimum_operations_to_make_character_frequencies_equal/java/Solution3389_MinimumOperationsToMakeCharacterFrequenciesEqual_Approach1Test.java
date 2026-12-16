package leetcode.dp.lc_3389_minimum_operations_to_make_character_frequencies_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1}.
 * Problem: Minimum Operations to Make Character Frequencies Equal - https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1Test {

    private final Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1 solution = new Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "acab"
        // Output: 1
        String s = "acab";
        int expected = 1;

        int actual = solution.makeStringGood(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "wddw"
        // Output: 0
        String s = "wddw";
        int expected = 0;

        int actual = solution.makeStringGood(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aaabc"
        // Output: 2
        String s = "aaabc";
        int expected = 2;

        int actual = solution.makeStringGood(s);

        assertEquals(expected, actual);
    }
}
