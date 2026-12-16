package leetcode.two_pointers.lc_1960_maximum_product_of_the_length_of_two_palindromic_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings}.
 * Problem: Maximum Product of the Length of Two Palindromic Substrings - https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstringsTest {

    private final Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings solution = new Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ababbb"
        // Output: 9
        String s = "ababbb";
        long expected = 9L;

        long actual = solution.maxProduct(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "zaaaxbbby"
        // Output: 9
        String s = "zaaaxbbby";
        long expected = 9L;

        long actual = solution.maxProduct(s);

        assertEquals(expected, actual);
    }
}
