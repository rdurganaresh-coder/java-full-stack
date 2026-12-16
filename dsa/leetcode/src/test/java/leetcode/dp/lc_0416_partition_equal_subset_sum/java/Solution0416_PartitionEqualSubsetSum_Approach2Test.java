package leetcode.dp.lc_0416_partition_equal_subset_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0416_PartitionEqualSubsetSum_Approach2}.
 * Problem: Partition Equal Subset Sum - https://leetcode.com/problems/partition-equal-subset-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0416_PartitionEqualSubsetSum_Approach2Test {

    private final Solution0416_PartitionEqualSubsetSum_Approach2 solution = new Solution0416_PartitionEqualSubsetSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,5,11,5]
        // Output: true
        int[] nums = new int[]{1, 5, 11, 5};
        boolean expected = true;

        boolean actual = solution.canPartition(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,5]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 5};
        boolean expected = false;

        boolean actual = solution.canPartition(nums);

        assertEquals(expected, actual);
    }
}
