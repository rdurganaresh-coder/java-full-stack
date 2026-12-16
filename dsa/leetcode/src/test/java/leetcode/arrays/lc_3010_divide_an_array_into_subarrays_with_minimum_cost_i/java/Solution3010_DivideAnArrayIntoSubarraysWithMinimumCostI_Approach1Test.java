package leetcode.arrays.lc_3010_divide_an_array_into_subarrays_with_minimum_cost_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1}.
 * Problem: Divide an Array Into Subarrays With Minimum Cost I - https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1Test {

    private final Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1 solution = new Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,12]
        // Output: 6
        int[] nums = new int[]{1, 2, 3, 12};
        int expected = 6;

        int actual = solution.minimumCost(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,4,3]
        // Output: 12
        int[] nums = new int[]{5, 4, 3};
        int expected = 12;

        int actual = solution.minimumCost(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [10,3,1,1]
        // Output: 12
        int[] nums = new int[]{10, 3, 1, 1};
        int expected = 12;

        int actual = solution.minimumCost(nums);

        assertEquals(expected, actual);
    }
}
