package leetcode.strings.lc_1647_minimum_deletions_to_make_character_frequencies_unique.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique}.
 * Problem: Minimum Deletions to Make Character Frequencies Unique - https://leetcode.com/problems/minimum-deletions-to-make-character-frequencies-unique/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUniqueTest {

    private final Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique solution = new Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aab"
        // Output: 0
        String s = "aab";
        int expected = 0;

        int actual = solution.minDeletions(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaabbbcc"
        // Output: 2
        String s = "aaabbbcc";
        int expected = 2;

        int actual = solution.minDeletions(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "ceabaacb"
        // Output: 2
        String s = "ceabaacb";
        int expected = 2;

        int actual = solution.minDeletions(s);

        assertEquals(expected, actual);
    }
}
