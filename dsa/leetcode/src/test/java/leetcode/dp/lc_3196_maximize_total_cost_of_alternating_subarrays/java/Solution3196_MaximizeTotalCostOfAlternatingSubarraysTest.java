package leetcode.dp.lc_3196_maximize_total_cost_of_alternating_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3196_MaximizeTotalCostOfAlternatingSubarrays}.
 * Problem: Maximize Total Cost of Alternating Subarrays - https://leetcode.com/problems/maximize-total-cost-of-alternating-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3196_MaximizeTotalCostOfAlternatingSubarraysTest {

    private final Solution3196_MaximizeTotalCostOfAlternatingSubarrays solution = new Solution3196_MaximizeTotalCostOfAlternatingSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-2,3,4]
        // Output: 10
        int[] nums = new int[]{1, -2, 3, 4};
        long expected = 10L;

        long actual = solution.maximumTotalCost(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,-1,1,-1]
        // Output: 4
        int[] nums = new int[]{1, -1, 1, -1};
        long expected = 4L;

        long actual = solution.maximumTotalCost(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0]
        // Output: 0
        int[] nums = new int[]{0};
        long expected = 0L;

        long actual = solution.maximumTotalCost(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  nums = [1,-1]
        // Output: 2
        int[] nums = new int[]{1, -1};
        long expected = 2L;

        long actual = solution.maximumTotalCost(nums);

        assertEquals(expected, actual);
    }
}
