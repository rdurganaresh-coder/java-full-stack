package leetcode.trees.lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2}.
 * Problem: Maximize Subarray Sum After Removing All Occurrences of One Element - https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2Test {

    private final Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2 solution = new Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-3,2,-2,-1,3,-2,3]
        // Output: 7
        int[] nums = new int[]{-3, 2, -2, -1, 3, -2, 3};
        long expected = 7L;

        long actual = solution.maxSubarraySum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 10
        int[] nums = new int[]{1, 2, 3, 4};
        long expected = 10L;

        long actual = solution.maxSubarraySum(nums);

        assertEquals(expected, actual);
    }
}
