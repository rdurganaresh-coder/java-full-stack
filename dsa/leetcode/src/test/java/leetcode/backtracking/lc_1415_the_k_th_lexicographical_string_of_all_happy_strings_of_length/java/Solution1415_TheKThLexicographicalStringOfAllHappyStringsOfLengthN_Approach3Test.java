package leetcode.backtracking.lc_1415_the_k_th_lexicographical_string_of_all_happy_strings_of_length.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3}.
 * Problem: The k-th Lexicographical String of All Happy Strings of Length n - https://leetcode.com/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3Test {

    private final Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3 solution = new Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, k = 3
        // Output: "c"
        int n = 1;
        int k = 3;
        String expected = "c";

        String actual = solution.getHappyString(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, k = 4
        // Output: ""
        int n = 1;
        int k = 4;
        String expected = "";

        String actual = solution.getHappyString(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, k = 9
        // Output: "cab"
        int n = 3;
        int k = 9;
        String expected = "cab";

        String actual = solution.getHappyString(n, k);

        assertEquals(expected, actual);
    }
}
