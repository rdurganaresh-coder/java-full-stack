package leetcode.two_pointers.lc_2401_longest_nice_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2401_LongestNiceSubarray_Approach1}.
 * Problem: Longest Nice Subarray - https://leetcode.com/problems/longest-nice-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2401_LongestNiceSubarray_Approach1Test {

    private final Solution2401_LongestNiceSubarray_Approach1 solution = new Solution2401_LongestNiceSubarray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,8,48,10]
        // Output: 3
        int[] nums = new int[]{1, 3, 8, 48, 10};
        int expected = 3;

        int actual = solution.longestNiceSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,5,11,13]
        // Output: 1
        int[] nums = new int[]{3, 1, 5, 11, 13};
        int expected = 1;

        int actual = solution.longestNiceSubarray(nums);

        assertEquals(expected, actual);
    }
}
