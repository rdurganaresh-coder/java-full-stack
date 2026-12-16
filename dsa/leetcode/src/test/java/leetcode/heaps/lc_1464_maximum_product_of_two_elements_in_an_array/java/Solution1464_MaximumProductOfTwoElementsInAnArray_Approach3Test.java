package leetcode.heaps.lc_1464_maximum_product_of_two_elements_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3}.
 * Problem: Maximum Product of Two Elements in an Array - https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3Test {

    private final Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3 solution = new Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,5,2]
        // Output: 12
        int[] nums = new int[]{3, 4, 5, 2};
        int expected = 12;

        int actual = solution.maxProduct(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5,4,5]
        // Output: 16
        int[] nums = new int[]{1, 5, 4, 5};
        int expected = 16;

        int actual = solution.maxProduct(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,7]
        // Output: 12
        int[] nums = new int[]{3, 7};
        int expected = 12;

        int actual = solution.maxProduct(nums);

        assertEquals(expected, actual);
    }
}
