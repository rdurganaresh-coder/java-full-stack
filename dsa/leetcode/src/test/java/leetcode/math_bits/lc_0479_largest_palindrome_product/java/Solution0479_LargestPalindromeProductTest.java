package leetcode.math_bits.lc_0479_largest_palindrome_product.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0479_LargestPalindromeProduct}.
 * Problem: Largest Palindrome Product - https://leetcode.com/problems/largest-palindrome-product/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0479_LargestPalindromeProductTest {

    private final Solution0479_LargestPalindromeProduct solution = new Solution0479_LargestPalindromeProduct();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 987
        int n = 2;
        int expected = 987;

        int actual = solution.largestPalindrome(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 9
        int n = 1;
        int expected = 9;

        int actual = solution.largestPalindrome(n);

        assertEquals(expected, actual);
    }
}
