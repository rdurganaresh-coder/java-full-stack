package leetcode.arrays.lc_2765_longest_alternating_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2765_LongestAlternatingSubarray}.
 * Problem: Longest Alternating Subarray - https://leetcode.com/problems/longest-alternating-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2765_LongestAlternatingSubarrayTest {

    private final Solution2765_LongestAlternatingSubarray solution = new Solution2765_LongestAlternatingSubarray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,4,3,4]
        // Output: 4
        int[] nums = new int[]{2, 3, 4, 3, 4};
        int expected = 4;

        int actual = solution.alternatingSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,5,6]
        // Output: 2
        int[] nums = new int[]{4, 5, 6};
        int expected = 2;

        int actual = solution.alternatingSubarray(nums);

        assertEquals(expected, actual);
    }
}
