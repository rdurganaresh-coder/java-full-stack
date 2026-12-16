package leetcode.dp.lc_0698_partition_to_k_equal_sum_subsets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0698_PartitionToKEqualSumSubsets}.
 * Problem: Partition to K Equal Sum Subsets - https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0698_PartitionToKEqualSumSubsetsTest {

    private final Solution0698_PartitionToKEqualSumSubsets solution = new Solution0698_PartitionToKEqualSumSubsets();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,2,3,5,2,1], k = 4
        // Output: true
        int[] nums = new int[]{4, 3, 2, 3, 5, 2, 1};
        int k = 4;
        boolean expected = true;

        boolean actual = solution.canPartitionKSubsets(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4], k = 3
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4};
        int k = 3;
        boolean expected = false;

        boolean actual = solution.canPartitionKSubsets(nums, k);

        assertEquals(expected, actual);
    }
}
