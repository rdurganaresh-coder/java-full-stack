package leetcode.two_pointers.lc_1156_swap_for_longest_repeated_character_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3}.
 * Problem: Swap For Longest Repeated Character Substring - https://leetcode.com/problems/swap-for-longest-repeated-character-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3Test {

    private final Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3 solution = new Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "ababa"
        // Output: 3
        String text = "ababa";
        int expected = 3;

        int actual = solution.maxRepOpt1(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "aaabaaa"
        // Output: 6
        String text = "aaabaaa";
        int expected = 6;

        int actual = solution.maxRepOpt1(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  text = "aaaaa"
        // Output: 5
        String text = "aaaaa";
        int expected = 5;

        int actual = solution.maxRepOpt1(text);

        assertEquals(expected, actual);
    }
}
