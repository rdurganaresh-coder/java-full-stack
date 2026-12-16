package leetcode.dp.lc_3229_minimum_operations_to_make_array_equal_to_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2}.
 * Problem: Minimum Operations to Make Array Equal to Target - https://leetcode.com/problems/minimum-operations-to-make-array-equal-to-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2Test {

    private final Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2 solution = new Solution3229_MinimumOperationsToMakeArrayEqualToTarget_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,5,1,2], target = [4,6,2,4]
        // Output: 2
        int[] nums = new int[]{3, 5, 1, 2};
        int[] target = new int[]{4, 6, 2, 4};
        long expected = 2L;

        long actual = solution.minimumOperations(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,2], target = [2,1,4]
        // Output: 5
        int[] nums = new int[]{1, 3, 2};
        int[] target = new int[]{2, 1, 4};
        long expected = 5L;

        long actual = solution.minimumOperations(nums, target);

        assertEquals(expected, actual);
    }
}
