package leetcode.strings.lc_1941_check_if_all_characters_have_equal_number_of_occurrences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2}.
 * Problem: Check if All Characters Have Equal Number of Occurrences - https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2Test {

    private final Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2 solution = new Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abacbc"
        // Output: true
        String se = "abacbc";
        boolean expected = true;

        boolean actual = solution.areOccurrencesEqual(se);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaabb"
        // Output: false
        String se = "aaabb";
        boolean expected = false;

        boolean actual = solution.areOccurrencesEqual(se);

        assertEquals(expected, actual);
    }
}
