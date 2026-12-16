package leetcode.dp.lc_3578_count_partitions_with_max_min_difference_at_most_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2}.
 * Problem: Count Partitions With Max-Min Difference at Most K - https://leetcode.com/problems/count-partitions-with-max-min-difference-at-most-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2Test {

    private final Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2 solution = new Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [9,4,1,3,7], k = 4
        // Output: 6
        int[] nums = new int[]{9, 4, 1, 3, 7};
        int k = 4;
        int expected = 6;

        int actual = solution.countPartitions(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,3,4], k = 0
        // Output: 2
        int[] nums = new int[]{3, 3, 4};
        int k = 0;
        int expected = 2;

        int actual = solution.countPartitions(nums, k);

        assertEquals(expected, actual);
    }
}
