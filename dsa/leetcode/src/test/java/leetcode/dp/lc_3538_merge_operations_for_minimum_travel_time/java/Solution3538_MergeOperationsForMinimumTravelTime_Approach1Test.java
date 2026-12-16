package leetcode.dp.lc_3538_merge_operations_for_minimum_travel_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3538_MergeOperationsForMinimumTravelTime_Approach1}.
 * Problem: Merge Operations for Minimum Travel Time - https://leetcode.com/problems/merge-operations-for-minimum-travel-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3538_MergeOperationsForMinimumTravelTime_Approach1Test {

    private final Solution3538_MergeOperationsForMinimumTravelTime_Approach1 solution = new Solution3538_MergeOperationsForMinimumTravelTime_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  l = 10, n = 4, k = 1, position = [0,3,8,10], time = [5,8,3,6]
        // Output: 62
        int l = 10;
        int n = 4;
        int k = 1;
        int[] positions = new int[]{0, 3, 8, 10};
        int[] times = new int[]{5, 8, 3, 6};
        int expected = 62;

        int actual = solution.minTravelTime(l, n, k, positions, times);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  l = 5, n = 5, k = 1, position = [0,1,2,3,5], time = [8,3,9,3,3]
        // Output: 34
        int l = 5;
        int n = 5;
        int k = 1;
        int[] positions = new int[]{0, 1, 2, 3, 5};
        int[] times = new int[]{8, 3, 9, 3, 3};
        int expected = 34;

        int actual = solution.minTravelTime(l, n, k, positions, times);

        assertEquals(expected, actual);
    }
}
