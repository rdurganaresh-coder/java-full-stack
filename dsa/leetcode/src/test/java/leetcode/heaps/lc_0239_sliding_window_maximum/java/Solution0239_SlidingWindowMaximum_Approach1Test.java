package leetcode.heaps.lc_0239_sliding_window_maximum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0239_SlidingWindowMaximum_Approach1}.
 * Problem: Sliding Window Maximum - https://leetcode.com/problems/sliding-window-maximum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0239_SlidingWindowMaximum_Approach1Test {

    private final Solution0239_SlidingWindowMaximum_Approach1 solution = new Solution0239_SlidingWindowMaximum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,-1,-3,5,3,6,7], k = 3
        // Output: [3,3,5,5,6,7]
        int[] nums = new int[]{1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] expected = new int[]{3, 3, 5, 5, 6, 7};

        int[] actual = solution.maxSlidingWindow(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1], k = 1
        // Output: [1]
        int[] nums = new int[]{1};
        int k = 1;
        int[] expected = new int[]{1};

        int[] actual = solution.maxSlidingWindow(nums, k);

        assertArrayEquals(expected, actual);
    }
}
