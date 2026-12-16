package leetcode.arrays.lc_2789_largest_element_in_an_array_after_merge_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2789_LargestElementInAnArrayAfterMergeOperations}.
 * Problem: Largest Element in an Array after Merge Operations - https://leetcode.com/problems/largest-element-in-an-array-after-merge-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2789_LargestElementInAnArrayAfterMergeOperationsTest {

    private final Solution2789_LargestElementInAnArrayAfterMergeOperations solution = new Solution2789_LargestElementInAnArrayAfterMergeOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,7,9,3]
        // Output: 21
        int[] nums = new int[]{2, 3, 7, 9, 3};
        long expected = 21L;

        long actual = solution.maxArrayValue(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,3,3]
        // Output: 11
        int[] nums = new int[]{5, 3, 3};
        long expected = 11L;

        long actual = solution.maxArrayValue(nums);

        assertEquals(expected, actual);
    }
}
