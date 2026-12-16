package leetcode.arrays.lc_2488_count_subarrays_with_median_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2488_CountSubarraysWithMedianK_Approach2}.
 * Problem: Count Subarrays With Median K - https://leetcode.com/problems/count-subarrays-with-median-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2488_CountSubarraysWithMedianK_Approach2Test {

    private final Solution2488_CountSubarraysWithMedianK_Approach2 solution = new Solution2488_CountSubarraysWithMedianK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,1,4,5], k = 4
        // Output: 3
        int[] nums = new int[]{3, 2, 1, 4, 5};
        int k = 4;
        int expected = 3;

        int actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,1], k = 3
        // Output: 1
        int[] nums = new int[]{2, 3, 1};
        int k = 3;
        int expected = 1;

        int actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }
}
