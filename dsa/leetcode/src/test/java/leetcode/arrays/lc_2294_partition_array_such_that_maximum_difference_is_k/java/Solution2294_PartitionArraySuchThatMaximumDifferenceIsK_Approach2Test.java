package leetcode.arrays.lc_2294_partition_array_such_that_maximum_difference_is_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2}.
 * Problem: Partition Array Such That Maximum Difference Is K - https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2Test {

    private final Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2 solution = new Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,6,1,2,5], k = 2
        // Output: 2
        int[] power = new int[]{3, 6, 1, 2, 5};
        int k = 2;
        int expected = 2;

        int actual = solution.partitionArray(power, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3], k = 1
        // Output: 2
        int[] power = new int[]{1, 2, 3};
        int k = 1;
        int expected = 2;

        int actual = solution.partitionArray(power, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,2,4,5], k = 0
        // Output: 3
        int[] power = new int[]{2, 2, 4, 5};
        int k = 0;
        int expected = 3;

        int actual = solution.partitionArray(power, k);

        assertEquals(expected, actual);
    }
}
