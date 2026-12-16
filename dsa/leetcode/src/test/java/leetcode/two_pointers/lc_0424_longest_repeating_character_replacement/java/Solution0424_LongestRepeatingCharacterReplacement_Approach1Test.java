package leetcode.two_pointers.lc_0424_longest_repeating_character_replacement.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0424_LongestRepeatingCharacterReplacement_Approach1}.
 * Problem: Longest Repeating Character Replacement - https://leetcode.com/problems/longest-repeating-character-replacement/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0424_LongestRepeatingCharacterReplacement_Approach1Test {

    private final Solution0424_LongestRepeatingCharacterReplacement_Approach1 solution = new Solution0424_LongestRepeatingCharacterReplacement_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ABAB", k = 2
        // Output: 4
        String s = "ABAB";
        int k = 2;
        int expected = 4;

        int actual = solution.characterReplacement(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "AABABBA", k = 1
        // Output: 4
        String s = "AABABBA";
        int k = 1;
        int expected = 4;

        int actual = solution.characterReplacement(s, k);

        assertEquals(expected, actual);
    }
}
