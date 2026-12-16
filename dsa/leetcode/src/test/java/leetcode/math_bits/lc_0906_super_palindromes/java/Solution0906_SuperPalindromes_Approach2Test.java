package leetcode.math_bits.lc_0906_super_palindromes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0906_SuperPalindromes_Approach2}.
 * Problem: Super Palindromes - https://leetcode.com/problems/super-palindromes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0906_SuperPalindromes_Approach2Test {

    private final Solution0906_SuperPalindromes_Approach2 solution = new Solution0906_SuperPalindromes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  left = "4", right = "1000"
        // Output: 4
        String left = "4";
        String right = "1000";
        int expected = 4;

        int actual = solution.superpalindromesInRange(left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  left = "1", right = "2"
        // Output: 1
        String left = "1";
        String right = "2";
        int expected = 1;

        int actual = solution.superpalindromesInRange(left, right);

        assertEquals(expected, actual);
    }
}
