package leetcode.dp.lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference}.
 * Problem: Partition Array Into Two Arrays to Minimize Sum Difference - https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifferenceTest {

    private final Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference solution = new Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,9,7,3]
        // Output: 2
        int[] nums = new int[]{3, 9, 7, 3};
        int expected = 2;

        int actual = solution.minimumDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-36,36]
        // Output: 72
        int[] nums = new int[]{-36, 36};
        int expected = 72;

        int actual = solution.minimumDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,-1,0,4,-2,-9]
        // Output: 0
        int[] nums = new int[]{2, -1, 0, 4, -2, -9};
        int expected = 0;

        int actual = solution.minimumDifference(nums);

        assertEquals(expected, actual);
    }
}
