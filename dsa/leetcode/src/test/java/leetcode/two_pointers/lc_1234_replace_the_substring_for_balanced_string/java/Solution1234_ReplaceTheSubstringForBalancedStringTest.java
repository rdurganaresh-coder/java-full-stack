package leetcode.two_pointers.lc_1234_replace_the_substring_for_balanced_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1234_ReplaceTheSubstringForBalancedString}.
 * Problem: Replace the Substring for Balanced String - https://leetcode.com/problems/replace-the-substring-for-balanced-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1234_ReplaceTheSubstringForBalancedStringTest {

    private final Solution1234_ReplaceTheSubstringForBalancedString solution = new Solution1234_ReplaceTheSubstringForBalancedString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "QWER"
        // Output: 0
        String s = "QWER";
        int expected = 0;

        int actual = solution.balancedString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "QQWE"
        // Output: 1
        String s = "QQWE";
        int expected = 1;

        int actual = solution.balancedString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "QQQW"
        // Output: 2
        String s = "QQQW";
        int expected = 2;

        int actual = solution.balancedString(s);

        assertEquals(expected, actual);
    }
}
