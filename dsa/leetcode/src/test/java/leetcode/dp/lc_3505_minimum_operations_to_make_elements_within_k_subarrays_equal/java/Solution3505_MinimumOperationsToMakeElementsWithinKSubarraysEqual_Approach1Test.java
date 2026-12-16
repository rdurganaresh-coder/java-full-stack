package leetcode.dp.lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1}.
 * Problem: Minimum Operations to Make Elements Within K Subarrays Equal - https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1Test {

    private final Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1 solution = new Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,-2,1,3,7,3,6,4,-1], x = 3, k = 2
        // Output: 8
        int[] nums = new int[]{5, -2, 1, 3, 7, 3, 6, 4, -1};
        int x = 3;
        int k = 2;
        long expected = 8L;

        long actual = solution.minOperations(nums, x, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9,-2,-2,-2,1,5], x = 2, k = 2
        // Output: 3
        int[] nums = new int[]{9, -2, -2, -2, 1, 5};
        int x = 2;
        int k = 2;
        long expected = 3L;

        long actual = solution.minOperations(nums, x, k);

        assertEquals(expected, actual);
    }
}
