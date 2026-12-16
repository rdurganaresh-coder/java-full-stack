package leetcode.two_pointers.lc_3411_maximum_subarray_with_equal_products.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3411_MaximumSubarrayWithEqualProducts_Approach3}.
 * Problem: Maximum Subarray With Equal Products - https://leetcode.com/problems/maximum-subarray-with-equal-products/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3411_MaximumSubarrayWithEqualProducts_Approach3Test {

    private final Solution3411_MaximumSubarrayWithEqualProducts_Approach3 solution = new Solution3411_MaximumSubarrayWithEqualProducts_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,2,1,1,1]
        // Output: 5
        int[] nums = new int[]{1, 2, 1, 2, 1, 1, 1};
        int expected = 5;

        int actual = solution.maxLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,4,5,6]
        // Output: 3
        int[] nums = new int[]{2, 3, 4, 5, 6};
        int expected = 3;

        int actual = solution.maxLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,1,4,5,1]
        // Output: 5
        int[] nums = new int[]{1, 2, 3, 1, 4, 5, 1};
        int expected = 5;

        int actual = solution.maxLength(nums);

        assertEquals(expected, actual);
    }
}
