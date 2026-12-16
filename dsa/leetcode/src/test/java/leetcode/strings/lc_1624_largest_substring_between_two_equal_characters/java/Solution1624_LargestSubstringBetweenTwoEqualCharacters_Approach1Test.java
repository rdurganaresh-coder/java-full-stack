package leetcode.strings.lc_1624_largest_substring_between_two_equal_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1}.
 * Problem: Largest Substring Between Two Equal Characters - https://leetcode.com/problems/largest-substring-between-two-equal-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1Test {

    private final Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1 solution = new Solution1624_LargestSubstringBetweenTwoEqualCharacters_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aa"
        // Output: 0
        String s = "aa";
        int expected = 0;

        int actual = solution.maxLengthBetweenEqualCharacters(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abca"
        // Output: 2
        String s = "abca";
        int expected = 2;

        int actual = solution.maxLengthBetweenEqualCharacters(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "cbzxy"
        // Output: -1
        String s = "cbzxy";
        int expected = -1;

        int actual = solution.maxLengthBetweenEqualCharacters(s);

        assertEquals(expected, actual);
    }
}
