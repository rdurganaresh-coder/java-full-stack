package leetcode.strings.lc_3121_count_the_number_of_special_characters_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3}.
 * Problem: Count the Number of Special Characters II - https://leetcode.com/problems/count-the-number-of-special-characters-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3Test {

    private final Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3 solution = new Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "aaAbcBC"
        // Output: 3
        String word = "aaAbcBC";
        int expected = 3;

        int actual = solution.numberOfSpecialChars(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "abc"
        // Output: 0
        String word = "abc";
        int expected = 0;

        int actual = solution.numberOfSpecialChars(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "AbBCab"
        // Output: 0
        String word = "AbBCab";
        int expected = 0;

        int actual = solution.numberOfSpecialChars(word);

        assertEquals(expected, actual);
    }
}
