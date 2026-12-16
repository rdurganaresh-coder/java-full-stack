package leetcode.math_bits.lc_2541_minimum_operations_to_make_array_equal_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2541_MinimumOperationsToMakeArrayEqualIi}.
 * Problem: Minimum Operations to Make Array Equal II - https://leetcode.com/problems/minimum-operations-to-make-array-equal-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2541_MinimumOperationsToMakeArrayEqualIiTest {

    private final Solution2541_MinimumOperationsToMakeArrayEqualIi solution = new Solution2541_MinimumOperationsToMakeArrayEqualIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [4,3,1,4], nums2 = [1,3,7,1], k = 3
        // Output: 2
        int[] nums1 = new int[]{4, 3, 1, 4};
        int[] nums2 = new int[]{1, 3, 7, 1};
        int k = 3;
        long expected = 2L;

        long actual = solution.minOperations(nums1, nums2, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [3,8,5,2], nums2 = [2,4,1,6], k = 1
        // Output: -1
        int[] nums1 = new int[]{3, 8, 5, 2};
        int[] nums2 = new int[]{2, 4, 1, 6};
        int k = 1;
        long expected = -1L;

        long actual = solution.minOperations(nums1, nums2, k);

        assertEquals(expected, actual);
    }
}
