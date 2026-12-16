package leetcode.dp.lc_1043_partition_array_for_maximum_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1043_PartitionArrayForMaximumSum_Approach1}.
 * Problem: Partition Array for Maximum Sum - https://leetcode.com/problems/partition-array-for-maximum-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1043_PartitionArrayForMaximumSum_Approach1Test {

    private final Solution1043_PartitionArrayForMaximumSum_Approach1 solution = new Solution1043_PartitionArrayForMaximumSum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,15,7,9,2,5,10], k = 3
        // Output: 84
        int[] arr = new int[]{1, 15, 7, 9, 2, 5, 10};
        int k = 3;
        int expected = 84;

        int actual = solution.maxSumAfterPartitioning(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,4,1,5,7,3,6,1,9,9,3], k = 4
        // Output: 83
        int[] arr = new int[]{1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3};
        int k = 4;
        int expected = 83;

        int actual = solution.maxSumAfterPartitioning(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1], k = 1
        // Output: 1
        int[] arr = new int[]{1};
        int k = 1;
        int expected = 1;

        int actual = solution.maxSumAfterPartitioning(arr, k);

        assertEquals(expected, actual);
    }
}
