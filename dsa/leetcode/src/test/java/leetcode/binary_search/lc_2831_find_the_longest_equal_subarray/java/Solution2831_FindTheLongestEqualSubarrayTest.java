package leetcode.binary_search.lc_2831_find_the_longest_equal_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2831_FindTheLongestEqualSubarray}.
 * Problem: Find the Longest Equal Subarray - https://leetcode.com/problems/find-the-longest-equal-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2831_FindTheLongestEqualSubarrayTest {

    private final Solution2831_FindTheLongestEqualSubarray solution = new Solution2831_FindTheLongestEqualSubarray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,3,1,3], k = 3
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(1, 3, 2, 3, 1, 3));
        int k = 3;
        int expected = 3;

        int actual = solution.longestEqualSubarray(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2,2,1,1], k = 2
        // Output: 4
        List<Integer> nums = new ArrayList<>(List.of(1, 1, 2, 2, 1, 1));
        int k = 2;
        int expected = 4;

        int actual = solution.longestEqualSubarray(nums, k);

        assertEquals(expected, actual);
    }
}
