package leetcode.two_pointers.lc_2653_sliding_subarray_beauty.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2653_SlidingSubarrayBeauty}.
 * Problem: Sliding Subarray Beauty - https://leetcode.com/problems/sliding-subarray-beauty/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2653_SlidingSubarrayBeautyTest {

    private final Solution2653_SlidingSubarrayBeauty solution = new Solution2653_SlidingSubarrayBeauty();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-1,-3,-2,3], k = 3, x = 2
        // Output: [-1,-2,-2]
        int[] nums = new int[]{1, -1, -3, -2, 3};
        int k = 3;
        int x = 2;
        int[] expected = new int[]{-1, -2, -2};

        int[] actual = solution.getSubarrayBeauty(nums, k, x);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,-2,-3,-4,-5], k = 2, x = 2
        // Output: [-1,-2,-3,-4]
        int[] nums = new int[]{-1, -2, -3, -4, -5};
        int k = 2;
        int x = 2;
        int[] expected = new int[]{-1, -2, -3, -4};

        int[] actual = solution.getSubarrayBeauty(nums, k, x);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-3,1,2,-3,0,-3], k = 2, x = 1
        // Output: [-3,0,-3,-3,-3]
        int[] nums = new int[]{-3, 1, 2, -3, 0, -3};
        int k = 2;
        int x = 1;
        int[] expected = new int[]{-3, 0, -3, -3, -3};

        int[] actual = solution.getSubarrayBeauty(nums, k, x);

        assertArrayEquals(expected, actual);
    }
}
