package leetcode.dp.lc_2060_check_if_an_original_string_exists_given_two_encoded_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2}.
 * Problem: Check if an Original String Exists Given Two Encoded Strings - https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2Test {

    private final Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2 solution = new Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "internationalization", s2 = "i18n"
        // Output: true
        String s1Str = "internationalization";
        String s2Str = "i18n";
        boolean expected = true;

        boolean actual = solution.possiblyEquals(s1Str, s2Str);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "l123e", s2 = "44"
        // Output: true
        String s1Str = "l123e";
        String s2Str = "44";
        boolean expected = true;

        boolean actual = solution.possiblyEquals(s1Str, s2Str);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s1 = "a5b", s2 = "c5b"
        // Output: false
        String s1Str = "a5b";
        String s2Str = "c5b";
        boolean expected = false;

        boolean actual = solution.possiblyEquals(s1Str, s2Str);

        assertEquals(expected, actual);
    }
}
