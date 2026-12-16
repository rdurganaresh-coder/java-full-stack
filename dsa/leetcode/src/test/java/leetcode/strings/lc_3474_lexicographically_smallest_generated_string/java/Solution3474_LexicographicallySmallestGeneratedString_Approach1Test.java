package leetcode.strings.lc_3474_lexicographically_smallest_generated_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3474_LexicographicallySmallestGeneratedString_Approach1}.
 * Problem: Lexicographically Smallest Generated String - https://leetcode.com/problems/lexicographically-smallest-generated-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3474_LexicographicallySmallestGeneratedString_Approach1Test {

    private final Solution3474_LexicographicallySmallestGeneratedString_Approach1 solution = new Solution3474_LexicographicallySmallestGeneratedString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  str1 = "TFTF", str2 = "ab"
        // Output: "ababa"
        String str1 = "TFTF";
        String str2 = "ab";
        String expected = "ababa";

        String actual = solution.generateString(str1, str2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  str1 = "TFTF", str2 = "abc"
        // Output: ""
        String str1 = "TFTF";
        String str2 = "abc";
        String expected = "";

        String actual = solution.generateString(str1, str2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  str1 = "F", str2 = "d"
        // Output: "a"
        String str1 = "F";
        String str2 = "d";
        String expected = "a";

        String actual = solution.generateString(str1, str2);

        assertEquals(expected, actual);
    }
}
