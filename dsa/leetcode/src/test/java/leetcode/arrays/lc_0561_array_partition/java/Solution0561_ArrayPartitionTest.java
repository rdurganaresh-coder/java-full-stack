package leetcode.arrays.lc_0561_array_partition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0561_ArrayPartition}.
 * Problem: Array Partition - https://leetcode.com/problems/array-partition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0561_ArrayPartitionTest {

    private final Solution0561_ArrayPartition solution = new Solution0561_ArrayPartition();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,3,2]
        // Output: 4
        int[] nums = new int[]{1, 4, 3, 2};
        int expected = 4;

        int actual = solution.arrayPairSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,2,6,5,1,2]
        // Output: 9
        int[] nums = new int[]{6, 2, 6, 5, 1, 2};
        int expected = 9;

        int actual = solution.arrayPairSum(nums);

        assertEquals(expected, actual);
    }
}
