package leetcode.arrays.lc_2025_maximum_number_of_ways_to_partition_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2}.
 * Problem: Maximum Number of Ways to Partition an Array - https://leetcode.com/problems/maximum-number-of-ways-to-partition-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2Test {

    private final Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2 solution = new Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,-1,2], k = 3
        // Output: 1
        int[] nums = new int[]{2, -1, 2};
        int k = 3;
        int expected = 1;

        int actual = solution.waysToPartition(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,0], k = 1
        // Output: 2
        int[] nums = new int[]{0, 0, 0};
        int k = 1;
        int expected = 2;

        int actual = solution.waysToPartition(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [22,4,-25,-20,-15,15,-16,7,19,-10,0,-13,-14], k = -33
        // Output: 4
        int[] nums = new int[]{22, 4, -25, -20, -15, 15, -16, 7, 19, -10, 0, -13, -14};
        int k = -33;
        int expected = 4;

        int actual = solution.waysToPartition(nums, k);

        assertEquals(expected, actual);
    }
}
