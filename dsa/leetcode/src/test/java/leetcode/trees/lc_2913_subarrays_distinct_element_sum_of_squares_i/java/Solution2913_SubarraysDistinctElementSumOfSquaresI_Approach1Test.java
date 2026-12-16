package leetcode.trees.lc_2913_subarrays_distinct_element_sum_of_squares_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1}.
 * Problem: Subarrays Distinct Element Sum of Squares I - https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1Test {

    private final Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1 solution = new Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1]
        // Output: 15
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 1));
        int expected = 15;

        int actual = solution.sumCounts(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1]
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(1, 1));
        int expected = 3;

        int actual = solution.sumCounts(nums);

        assertEquals(expected, actual);
    }
}
