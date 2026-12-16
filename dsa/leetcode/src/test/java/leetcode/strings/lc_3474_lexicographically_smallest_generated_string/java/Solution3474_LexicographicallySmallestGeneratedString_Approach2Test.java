package leetcode.strings.lc_3474_lexicographically_smallest_generated_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3474_LexicographicallySmallestGeneratedString_Approach2}.
 * Problem: Lexicographically Smallest Generated String - https://leetcode.com/problems/lexicographically-smallest-generated-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3474_LexicographicallySmallestGeneratedString_Approach2Test {

    private final Solution3474_LexicographicallySmallestGeneratedString_Approach2 solution = new Solution3474_LexicographicallySmallestGeneratedString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  str1 = "TFTF", str2 = "ab"
        // Output: "ababa"
        String S = "TFTF";
        String t = "ab";
        String expected = "ababa";

        String actual = solution.generateString(S, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  str1 = "TFTF", str2 = "abc"
        // Output: ""
        String S = "TFTF";
        String t = "abc";
        String expected = "";

        String actual = solution.generateString(S, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  str1 = "F", str2 = "d"
        // Output: "a"
        String S = "F";
        String t = "d";
        String expected = "a";

        String actual = solution.generateString(S, t);

        assertEquals(expected, actual);
    }
}
