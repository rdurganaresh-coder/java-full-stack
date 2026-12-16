package leetcode.binary_search.lc_2411_smallest_subarrays_with_maximum_bitwise_or.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2}.
 * Problem: Smallest Subarrays With Maximum Bitwise OR - https://leetcode.com/problems/smallest-subarrays-with-maximum-bitwise-or/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2Test {

    private final Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2 solution = new Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,2,1,3]
        // Output: [3,3,2,2,1]
        int[] nums = new int[]{1, 0, 2, 1, 3};
        int[] expected = new int[]{3, 3, 2, 2, 1};

        int[] actual = solution.smallestSubarrays(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2]
        // Output: [2,1]
        int[] nums = new int[]{1, 2};
        int[] expected = new int[]{2, 1};

        int[] actual = solution.smallestSubarrays(nums);

        assertArrayEquals(expected, actual);
    }
}
