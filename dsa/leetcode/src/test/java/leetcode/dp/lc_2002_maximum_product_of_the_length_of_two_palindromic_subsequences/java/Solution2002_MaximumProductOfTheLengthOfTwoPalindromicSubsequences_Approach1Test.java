package leetcode.dp.lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1}.
 * Problem: Maximum Product of the Length of Two Palindromic Subsequences - https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1Test {

    private final Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1 solution = new Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcodecom"
        // Output: 9
        String s = "leetcodecom";
        int expected = 9;

        int actual = solution.maxProduct(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "bb"
        // Output: 1
        String s = "bb";
        int expected = 1;

        int actual = solution.maxProduct(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "accbcaxxcxx"
        // Output: 25
        String s = "accbcaxxcxx";
        int expected = 25;

        int actual = solution.maxProduct(s);

        assertEquals(expected, actual);
    }
}
