package leetcode.binary_search.lc_0713_subarray_product_less_than_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0713_SubarrayProductLessThanK_Approach2}.
 * Problem: Subarray Product Less Than K - https://leetcode.com/problems/subarray-product-less-than-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0713_SubarrayProductLessThanK_Approach2Test {

    private final Solution0713_SubarrayProductLessThanK_Approach2 solution = new Solution0713_SubarrayProductLessThanK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,5,2,6], k = 100
        // Output: 8
        int[] nums = new int[]{10, 5, 2, 6};
        int k = 100;
        int expected = 8;

        int actual = solution.numSubarrayProductLessThanK(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3], k = 0
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        int k = 0;
        int expected = 0;

        int actual = solution.numSubarrayProductLessThanK(nums, k);

        assertEquals(expected, actual);
    }
}
