package leetcode.strings.lc_1844_replace_all_digits_with_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1844_ReplaceAllDigitsWithCharacters_Approach1}.
 * Problem: Replace All Digits with Characters - https://leetcode.com/problems/replace-all-digits-with-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1844_ReplaceAllDigitsWithCharacters_Approach1Test {

    private final Solution1844_ReplaceAllDigitsWithCharacters_Approach1 solution = new Solution1844_ReplaceAllDigitsWithCharacters_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "a1c1e1"
        // Output: "abcdef"
        String s = "a1c1e1";
        String expected = "abcdef";

        String actual = solution.replaceDigits(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a1b2c3d4e"
        // Output: "abbdcfdhe"
        String s = "a1b2c3d4e";
        String expected = "abbdcfdhe";

        String actual = solution.replaceDigits(s);

        assertEquals(expected, actual);
    }
}
