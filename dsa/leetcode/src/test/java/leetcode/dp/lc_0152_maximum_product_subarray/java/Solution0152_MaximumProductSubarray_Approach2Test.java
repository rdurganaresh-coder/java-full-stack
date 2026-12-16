package leetcode.dp.lc_0152_maximum_product_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0152_MaximumProductSubarray_Approach2}.
 * Problem: Maximum Product Subarray - https://leetcode.com/problems/maximum-product-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0152_MaximumProductSubarray_Approach2Test {

    private final Solution0152_MaximumProductSubarray_Approach2 solution = new Solution0152_MaximumProductSubarray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,-2,4]
        // Output: 6
        int[] nums = new int[]{2, 3, -2, 4};
        int expected = 6;

        int actual = solution.maxProduct(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-2,0,-1]
        // Output: 0
        int[] nums = new int[]{-2, 0, -1};
        int expected = 0;

        int actual = solution.maxProduct(nums);

        assertEquals(expected, actual);
    }
}
