package leetcode.dp.lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2}.
 * Problem: Maximum Product of Subsequences With an Alternating Sum Equal to K - https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2Test {

    private final Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2 solution = new Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], k = 2, limit = 10
        // Output: 6
        int[] a = new int[]{1, 2, 3};
        int k = 2;
        int l = 10;
        int expected = 6;

        int actual = solution.maxProduct(a, k, l);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,2,3], k = -5, limit = 12
        // Output: -1
        int[] a = new int[]{0, 2, 3};
        int k = -5;
        int l = 12;
        int expected = -1;

        int actual = solution.maxProduct(a, k, l);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,2,3,3], k = 0, limit = 9
        // Output: 9
        int[] a = new int[]{2, 2, 3, 3};
        int k = 0;
        int l = 9;
        int expected = 9;

        int actual = solution.maxProduct(a, k, l);

        assertEquals(expected, actual);
    }
}
