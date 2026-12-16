package leetcode.arrays.lc_0896_monotonic_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0896_MonotonicArray}.
 * Problem: Monotonic Array - https://leetcode.com/problems/monotonic-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0896_MonotonicArrayTest {

    private final Solution0896_MonotonicArray solution = new Solution0896_MonotonicArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,3]
        // Output: true
        int[] nums = new int[]{1, 2, 2, 3};
        boolean expected = true;

        boolean actual = solution.isMonotonic(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,5,4,4]
        // Output: true
        int[] nums = new int[]{6, 5, 4, 4};
        boolean expected = true;

        boolean actual = solution.isMonotonic(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3,2]
        // Output: false
        int[] nums = new int[]{1, 3, 2};
        boolean expected = false;

        boolean actual = solution.isMonotonic(nums);

        assertEquals(expected, actual);
    }
}
