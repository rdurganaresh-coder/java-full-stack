package leetcode.two_pointers.lc_1163_last_substring_in_lexicographical_order.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1163_LastSubstringInLexicographicalOrder}.
 * Problem: Last Substring in Lexicographical Order - https://leetcode.com/problems/last-substring-in-lexicographical-order/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1163_LastSubstringInLexicographicalOrderTest {

    private final Solution1163_LastSubstringInLexicographicalOrder solution = new Solution1163_LastSubstringInLexicographicalOrder();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abab"
        // Output: "bab"
        String s = "abab";
        String expected = "bab";

        String actual = solution.lastSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leetcode"
        // Output: "tcode"
        String s = "leetcode";
        String expected = "tcode";

        String actual = solution.lastSubstring(s);

        assertEquals(expected, actual);
    }
}
