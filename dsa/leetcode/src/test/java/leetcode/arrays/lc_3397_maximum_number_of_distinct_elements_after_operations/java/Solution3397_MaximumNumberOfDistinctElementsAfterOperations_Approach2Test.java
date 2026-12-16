package leetcode.arrays.lc_3397_maximum_number_of_distinct_elements_after_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2}.
 * Problem: Maximum Number of Distinct Elements After Operations - https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2Test {

    private final Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2 solution = new Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,3,3,4], k = 2
        // Output: 6
        int[] nums = new int[]{1, 2, 2, 3, 3, 4};
        int k = 2;
        int expected = 6;

        int actual = solution.maxDistinctElements(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,4,4,4], k = 1
        // Output: 3
        int[] nums = new int[]{4, 4, 4, 4};
        int k = 1;
        int expected = 3;

        int actual = solution.maxDistinctElements(nums, k);

        assertEquals(expected, actual);
    }
}
