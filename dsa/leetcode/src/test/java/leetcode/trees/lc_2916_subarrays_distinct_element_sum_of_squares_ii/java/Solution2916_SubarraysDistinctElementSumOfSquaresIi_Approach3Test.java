package leetcode.trees.lc_2916_subarrays_distinct_element_sum_of_squares_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3}.
 * Problem: Subarrays Distinct Element Sum of Squares II - https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3Test {

    private final Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3 solution = new Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1]
        // Output: 15
        int[] nums = new int[]{1, 2, 1};
        int expected = 15;

        int actual = solution.sumCounts(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2]
        // Output: 3
        int[] nums = new int[]{2, 2};
        int expected = 3;

        int actual = solution.sumCounts(nums);

        assertEquals(expected, actual);
    }
}
