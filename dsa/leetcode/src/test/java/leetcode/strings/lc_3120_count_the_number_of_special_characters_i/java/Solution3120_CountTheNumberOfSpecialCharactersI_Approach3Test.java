package leetcode.strings.lc_3120_count_the_number_of_special_characters_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3120_CountTheNumberOfSpecialCharactersI_Approach3}.
 * Problem: Count the Number of Special Characters I - https://leetcode.com/problems/count-the-number-of-special-characters-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3120_CountTheNumberOfSpecialCharactersI_Approach3Test {

    private final Solution3120_CountTheNumberOfSpecialCharactersI_Approach3 solution = new Solution3120_CountTheNumberOfSpecialCharactersI_Approach3();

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
        // Input:  word = "abBCab"
        // Output: 1
        String word = "abBCab";
        int expected = 1;

        int actual = solution.numberOfSpecialChars(word);

        assertEquals(expected, actual);
    }
}
