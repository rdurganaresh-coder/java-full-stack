package leetcode.stacks_queues.lc_1856_maximum_subarray_min_product.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1856_MaximumSubarrayMinProduct}.
 * Problem: Maximum Subarray Min-Product - https://leetcode.com/problems/maximum-subarray-min-product/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1856_MaximumSubarrayMinProductTest {

    private final Solution1856_MaximumSubarrayMinProduct solution = new Solution1856_MaximumSubarrayMinProduct();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,2]
        // Output: 14
        int[] nums = new int[]{1, 2, 3, 2};
        int expected = 14;

        int actual = solution.maxSumMinProduct(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,3,1,2]
        // Output: 18
        int[] nums = new int[]{2, 3, 3, 1, 2};
        int expected = 18;

        int actual = solution.maxSumMinProduct(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,1,5,6,4,2]
        // Output: 60
        int[] nums = new int[]{3, 1, 5, 6, 4, 2};
        int expected = 60;

        int actual = solution.maxSumMinProduct(nums);

        assertEquals(expected, actual);
    }
}
