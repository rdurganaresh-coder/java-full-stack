package leetcode.two_pointers.lc_2396_strictly_palindromic_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2396_StrictlyPalindromicNumber_Approach1}.
 * Problem: Strictly Palindromic Number - https://leetcode.com/problems/strictly-palindromic-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2396_StrictlyPalindromicNumber_Approach1Test {

    private final Solution2396_StrictlyPalindromicNumber_Approach1 solution = new Solution2396_StrictlyPalindromicNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 9
        // Output: false
        int n = 9;
        boolean expected = false;

        boolean actual = solution.isStrictlyPalindromic(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4
        // Output: false
        int n = 4;
        boolean expected = false;

        boolean actual = solution.isStrictlyPalindromic(n);

        assertEquals(expected, actual);
    }
}
