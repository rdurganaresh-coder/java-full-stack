package leetcode.strings.lc_1662_check_if_two_string_arrays_are_equivalent.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3}.
 * Problem: Check If Two String Arrays are Equivalent - https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3Test {

    private final Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3 solution = new Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = ["ab", "c"], word2 = ["a", "bc"]
        // Output: true
        String[] word1 = new String[]{"ab", "c"};
        String[] word2 = new String[]{"a", "bc"};
        boolean expected = true;

        boolean actual = solution.arrayStringsAreEqual(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = ["a", "cb"], word2 = ["ab", "c"]
        // Output: false
        String[] word1 = new String[]{"a", "cb"};
        String[] word2 = new String[]{"ab", "c"};
        boolean expected = false;

        boolean actual = solution.arrayStringsAreEqual(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1  = ["abc", "d", "defg"], word2 = ["abcddefg"]
        // Output: true
        String[] word1 = new String[]{"abc", "d", "defg"};
        String[] word2 = new String[]{"abcddefg"};
        boolean expected = true;

        boolean actual = solution.arrayStringsAreEqual(word1, word2);

        assertEquals(expected, actual);
    }
}
