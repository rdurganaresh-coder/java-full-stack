package leetcode.strings.lc_2384_largest_palindromic_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2384_LargestPalindromicNumber}.
 * Problem: Largest Palindromic Number - https://leetcode.com/problems/largest-palindromic-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2384_LargestPalindromicNumberTest {

    private final Solution2384_LargestPalindromicNumber solution = new Solution2384_LargestPalindromicNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "444947137"
        // Output: "7449447"
        String num = "444947137";
        String expected = "7449447";

        String actual = solution.largestPalindromic(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "00009"
        // Output: "9"
        String num = "00009";
        String expected = "9";

        String actual = solution.largestPalindromic(num);

        assertEquals(expected, actual);
    }
}
