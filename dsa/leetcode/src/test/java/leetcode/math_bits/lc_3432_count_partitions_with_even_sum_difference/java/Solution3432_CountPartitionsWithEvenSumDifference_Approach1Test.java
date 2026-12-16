package leetcode.math_bits.lc_3432_count_partitions_with_even_sum_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3432_CountPartitionsWithEvenSumDifference_Approach1}.
 * Problem: Count Partitions with Even Sum Difference - https://leetcode.com/problems/count-partitions-with-even-sum-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3432_CountPartitionsWithEvenSumDifference_Approach1Test {

    private final Solution3432_CountPartitionsWithEvenSumDifference_Approach1 solution = new Solution3432_CountPartitionsWithEvenSumDifference_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,10,3,7,6]
        // Output: 4
        int[] nums = new int[]{10, 10, 3, 7, 6};
        int expected = 4;

        int actual = solution.countPartitions(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,2]
        // Output: 0
        int[] nums = new int[]{1, 2, 2};
        int expected = 0;

        int actual = solution.countPartitions(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,4,6,8]
        // Output: 3
        int[] nums = new int[]{2, 4, 6, 8};
        int expected = 3;

        int actual = solution.countPartitions(nums);

        assertEquals(expected, actual);
    }
}
