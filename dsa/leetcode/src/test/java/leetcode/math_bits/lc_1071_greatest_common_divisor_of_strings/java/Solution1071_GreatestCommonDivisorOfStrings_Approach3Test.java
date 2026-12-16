package leetcode.math_bits.lc_1071_greatest_common_divisor_of_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1071_GreatestCommonDivisorOfStrings_Approach3}.
 * Problem: Greatest Common Divisor of Strings - https://leetcode.com/problems/greatest-common-divisor-of-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1071_GreatestCommonDivisorOfStrings_Approach3Test {

    private final Solution1071_GreatestCommonDivisorOfStrings_Approach3 solution = new Solution1071_GreatestCommonDivisorOfStrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  str1 = "ABCABC", str2 = "ABC"
        // Output: "ABC"
        String str1 = "ABCABC";
        String str2 = "ABC";
        String expected = "ABC";

        String actual = solution.gcdOfStrings(str1, str2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  str1 = "ABABAB", str2 = "ABAB"
        // Output: "AB"
        String str1 = "ABABAB";
        String str2 = "ABAB";
        String expected = "AB";

        String actual = solution.gcdOfStrings(str1, str2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  str1 = "LEET", str2 = "CODE"
        // Output: ""
        String str1 = "LEET";
        String str2 = "CODE";
        String expected = "";

        String actual = solution.gcdOfStrings(str1, str2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  str1 = "AAAAAB", str2 = "AAA"
        // Output: ""
        String str1 = "AAAAAB";
        String str2 = "AAA";
        String expected = "";

        String actual = solution.gcdOfStrings(str1, str2);

        assertEquals(expected, actual);
    }
}
