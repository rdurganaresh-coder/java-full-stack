package leetcode.stacks_queues.lc_2444_count_subarrays_with_fixed_bounds.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2444_CountSubarraysWithFixedBounds_Approach2}.
 * Problem: Count Subarrays With Fixed Bounds - https://leetcode.com/problems/count-subarrays-with-fixed-bounds/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2444_CountSubarraysWithFixedBounds_Approach2Test {

    private final Solution2444_CountSubarraysWithFixedBounds_Approach2 solution = new Solution2444_CountSubarraysWithFixedBounds_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,5,2,7,5], minK = 1, maxK = 5
        // Output: 2
        int[] nums = new int[]{1, 3, 5, 2, 7, 5};
        int minK = 1;
        int maxK = 5;
        long expected = 2L;

        long actual = solution.countSubarrays(nums, minK, maxK);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1], minK = 1, maxK = 1
        // Output: 10
        int[] nums = new int[]{1, 1, 1, 1};
        int minK = 1;
        int maxK = 1;
        long expected = 10L;

        long actual = solution.countSubarrays(nums, minK, maxK);

        assertEquals(expected, actual);
    }
}
