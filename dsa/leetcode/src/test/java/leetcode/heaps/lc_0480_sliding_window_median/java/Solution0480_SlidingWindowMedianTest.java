package leetcode.heaps.lc_0480_sliding_window_median.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0480_SlidingWindowMedian}.
 * Problem: Sliding Window Median - https://leetcode.com/problems/sliding-window-median/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0480_SlidingWindowMedianTest {

    private final Solution0480_SlidingWindowMedian solution = new Solution0480_SlidingWindowMedian();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,-1,-3,5,3,6,7], k = 3
        // Output: [1.00000,-1.00000,-1.00000,3.00000,5.00000,6.00000]
        int[] nums = new int[]{1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        double[] expected = new double[]{1.0, -1.0, -1.0, 3.0, 5.0, 6.0};

        double[] actual = solution.medianSlidingWindow(nums, k);

        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,2,3,1,4,2], k = 3
        // Output: [2.00000,3.00000,3.00000,3.00000,2.00000,3.00000,2.00000]
        int[] nums = new int[]{1, 2, 3, 4, 2, 3, 1, 4, 2};
        int k = 3;
        double[] expected = new double[]{2.0, 3.0, 3.0, 3.0, 2.0, 3.0, 2.0};

        double[] actual = solution.medianSlidingWindow(nums, k);

        assertArrayEquals(expected, actual, 1e-5);
    }
}
