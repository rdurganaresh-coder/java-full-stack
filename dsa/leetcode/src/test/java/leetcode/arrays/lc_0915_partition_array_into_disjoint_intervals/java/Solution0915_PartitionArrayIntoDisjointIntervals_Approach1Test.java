package leetcode.arrays.lc_0915_partition_array_into_disjoint_intervals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0915_PartitionArrayIntoDisjointIntervals_Approach1}.
 * Problem: Partition Array into Disjoint Intervals - https://leetcode.com/problems/partition-array-into-disjoint-intervals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0915_PartitionArrayIntoDisjointIntervals_Approach1Test {

    private final Solution0915_PartitionArrayIntoDisjointIntervals_Approach1 solution = new Solution0915_PartitionArrayIntoDisjointIntervals_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,0,3,8,6]
        // Output: 3
        int[] nums = new int[]{5, 0, 3, 8, 6};
        int expected = 3;

        int actual = solution.partitionDisjoint(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,0,6,12]
        // Output: 4
        int[] nums = new int[]{1, 1, 1, 0, 6, 12};
        int expected = 4;

        int actual = solution.partitionDisjoint(nums);

        assertEquals(expected, actual);
    }
}
