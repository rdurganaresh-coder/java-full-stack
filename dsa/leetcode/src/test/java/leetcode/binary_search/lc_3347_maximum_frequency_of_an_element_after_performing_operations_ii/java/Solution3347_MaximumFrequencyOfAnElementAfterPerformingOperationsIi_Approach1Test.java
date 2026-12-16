package leetcode.binary_search.lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1}.
 * Problem: Maximum Frequency of an Element After Performing Operations II - https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1Test {

    private final Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1 solution = new Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,5], k = 1, numOperations = 2
        // Output: 2
        int[] nums = new int[]{1, 4, 5};
        int k = 1;
        int numOperations = 2;
        int expected = 2;

        int actual = solution.maxFrequency(nums, k, numOperations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,11,20,20], k = 5, numOperations = 1
        // Output: 2
        int[] nums = new int[]{5, 11, 20, 20};
        int k = 5;
        int numOperations = 1;
        int expected = 2;

        int actual = solution.maxFrequency(nums, k, numOperations);

        assertEquals(expected, actual);
    }
}
