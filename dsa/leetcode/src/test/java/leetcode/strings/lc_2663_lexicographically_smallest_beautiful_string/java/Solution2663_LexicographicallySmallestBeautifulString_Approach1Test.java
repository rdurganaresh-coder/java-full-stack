package leetcode.strings.lc_2663_lexicographically_smallest_beautiful_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2663_LexicographicallySmallestBeautifulString_Approach1}.
 * Problem: Lexicographically Smallest Beautiful String - https://leetcode.com/problems/lexicographically-smallest-beautiful-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2663_LexicographicallySmallestBeautifulString_Approach1Test {

    private final Solution2663_LexicographicallySmallestBeautifulString_Approach1 solution = new Solution2663_LexicographicallySmallestBeautifulString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcz", k = 26
        // Output: "abda"
        String s = "abcz";
        int k = 26;
        String expected = "abda";

        String actual = solution.smallestBeautifulString(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "dc", k = 4
        // Output: ""
        String s = "dc";
        int k = 4;
        String expected = "";

        String actual = solution.smallestBeautifulString(s, k);

        assertEquals(expected, actual);
    }
}
