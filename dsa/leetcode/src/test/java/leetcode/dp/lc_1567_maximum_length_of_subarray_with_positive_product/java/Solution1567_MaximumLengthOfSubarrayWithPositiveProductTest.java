package leetcode.dp.lc_1567_maximum_length_of_subarray_with_positive_product.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1567_MaximumLengthOfSubarrayWithPositiveProduct}.
 * Problem: Maximum Length of Subarray With Positive Product - https://leetcode.com/problems/maximum-length-of-subarray-with-positive-product/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1567_MaximumLengthOfSubarrayWithPositiveProductTest {

    private final Solution1567_MaximumLengthOfSubarrayWithPositiveProduct solution = new Solution1567_MaximumLengthOfSubarrayWithPositiveProduct();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-2,-3,4]
        // Output: 4
        int[] nums = new int[]{1, -2, -3, 4};
        int expected = 4;

        int actual = solution.getMaxLen(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,-2,-3,-4]
        // Output: 3
        int[] nums = new int[]{0, 1, -2, -3, -4};
        int expected = 3;

        int actual = solution.getMaxLen(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,-2,-3,0,1]
        // Output: 2
        int[] nums = new int[]{-1, -2, -3, 0, 1};
        int expected = 2;

        int actual = solution.getMaxLen(nums);

        assertEquals(expected, actual);
    }
}
