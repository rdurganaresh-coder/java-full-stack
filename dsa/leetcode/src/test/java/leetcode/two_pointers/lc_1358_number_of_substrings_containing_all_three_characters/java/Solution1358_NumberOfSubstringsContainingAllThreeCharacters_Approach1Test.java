package leetcode.two_pointers.lc_1358_number_of_substrings_containing_all_three_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1}.
 * Problem: Number of Substrings Containing All Three Characters - https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1Test {

    private final Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1 solution = new Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcabc"
        // Output: 10
        String s = "abcabc";
        int expected = 10;

        int actual = solution.numberOfSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaacb"
        // Output: 3
        String s = "aaacb";
        int expected = 3;

        int actual = solution.numberOfSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abc"
        // Output: 1
        String s = "abc";
        int expected = 1;

        int actual = solution.numberOfSubstrings(s);

        assertEquals(expected, actual);
    }
}
