package leetcode.two_pointers.lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2}.
 * Problem: Maximum Product of First and Last Elements of a Subsequence - https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2Test {

    private final Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2 solution = new Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-1,-9,2,3,-2,-3,1], m = 1
        // Output: 81
        int[] nums = new int[]{-1, -9, 2, 3, -2, -3, 1};
        int m = 1;
        long expected = 81L;

        long actual = solution.maximumProduct(nums, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,-5,5,6,-4], m = 3
        // Output: 20
        int[] nums = new int[]{1, 3, -5, 5, 6, -4};
        int m = 3;
        long expected = 20L;

        long actual = solution.maximumProduct(nums, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,-1,2,-6,5,2,-5,7], m = 2
        // Output: 35
        int[] nums = new int[]{2, -1, 2, -6, 5, 2, -5, 7};
        int m = 2;
        long expected = 35L;

        long actual = solution.maximumProduct(nums, m);

        assertEquals(expected, actual);
    }
}
