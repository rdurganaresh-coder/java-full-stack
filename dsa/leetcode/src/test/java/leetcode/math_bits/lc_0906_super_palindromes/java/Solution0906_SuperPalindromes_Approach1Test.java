package leetcode.math_bits.lc_0906_super_palindromes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0906_SuperPalindromes_Approach1}.
 * Problem: Super Palindromes - https://leetcode.com/problems/super-palindromes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0906_SuperPalindromes_Approach1Test {

    private final Solution0906_SuperPalindromes_Approach1 solution = new Solution0906_SuperPalindromes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  left = "4", right = "1000"
        // Output: 4
        String sL = "4";
        String sR = "1000";
        int expected = 4;

        int actual = solution.superpalindromesInRange(sL, sR);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  left = "1", right = "2"
        // Output: 1
        String sL = "1";
        String sR = "2";
        int expected = 1;

        int actual = solution.superpalindromesInRange(sL, sR);

        assertEquals(expected, actual);
    }
}
