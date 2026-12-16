package leetcode.two_pointers.lc_0643_maximum_average_subarray_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0643_MaximumAverageSubarrayI_Approach1}.
 * Problem: Maximum Average Subarray I - https://leetcode.com/problems/maximum-average-subarray-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0643_MaximumAverageSubarrayI_Approach1Test {

    private final Solution0643_MaximumAverageSubarrayI_Approach1 solution = new Solution0643_MaximumAverageSubarrayI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,12,-5,-6,50,3], k = 4
        // Output: 12.75000
        int[] nums = new int[]{1, 12, -5, -6, 50, 3};
        int k = 4;
        double expected = 12.75;

        double actual = solution.findMaxAverage(nums, k);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5], k = 1
        // Output: 5.00000
        int[] nums = new int[]{5};
        int k = 1;
        double expected = 5.0;

        double actual = solution.findMaxAverage(nums, k);

        assertEquals(expected, actual, 1e-5);
    }
}
