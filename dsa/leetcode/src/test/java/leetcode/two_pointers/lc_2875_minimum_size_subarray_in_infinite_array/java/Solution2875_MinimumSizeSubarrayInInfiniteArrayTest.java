package leetcode.two_pointers.lc_2875_minimum_size_subarray_in_infinite_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2875_MinimumSizeSubarrayInInfiniteArray}.
 * Problem: Minimum Size Subarray in Infinite Array - https://leetcode.com/problems/minimum-size-subarray-in-infinite-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2875_MinimumSizeSubarrayInInfiniteArrayTest {

    private final Solution2875_MinimumSizeSubarrayInInfiniteArray solution = new Solution2875_MinimumSizeSubarrayInInfiniteArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], target = 5
        // Output: 2
        int[] nums = new int[]{1, 2, 3};
        int target = 5;
        int expected = 2;

        int actual = solution.minSizeSubarray(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,2,3], target = 4
        // Output: 2
        int[] nums = new int[]{1, 1, 1, 2, 3};
        int target = 4;
        int expected = 2;

        int actual = solution.minSizeSubarray(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,4,6,8], target = 3
        // Output: -1
        int[] nums = new int[]{2, 4, 6, 8};
        int target = 3;
        int expected = -1;

        int actual = solution.minSizeSubarray(nums, target);

        assertEquals(expected, actual);
    }
}
