package leetcode.dp.lc_2945_find_maximum_non_decreasing_array_length.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2945_FindMaximumNonDecreasingArrayLength}.
 * Problem: Find Maximum Non-decreasing Array Length - https://leetcode.com/problems/find-maximum-non-decreasing-array-length/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2945_FindMaximumNonDecreasingArrayLengthTest {

    private final Solution2945_FindMaximumNonDecreasingArrayLength solution = new Solution2945_FindMaximumNonDecreasingArrayLength();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,2,2]
        // Output: 1
        int[] nums = new int[]{5, 2, 2};
        int expected = 1;

        int actual = solution.findMaximumLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 4;

        int actual = solution.findMaximumLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,3,2,6]
        // Output: 3
        int[] nums = new int[]{4, 3, 2, 6};
        int expected = 3;

        int actual = solution.findMaximumLength(nums);

        assertEquals(expected, actual);
    }
}
