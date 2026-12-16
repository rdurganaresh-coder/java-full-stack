package leetcode.design.lc_2382_maximum_segment_sum_after_removals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2382_MaximumSegmentSumAfterRemovals}.
 * Problem: Maximum Segment Sum After Removals - https://leetcode.com/problems/maximum-segment-sum-after-removals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2382_MaximumSegmentSumAfterRemovalsTest {

    private final Solution2382_MaximumSegmentSumAfterRemovals solution = new Solution2382_MaximumSegmentSumAfterRemovals();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,5,6,1], removeQueries = [0,3,2,4,1]
        // Output: [14,7,2,2,0]
        int[] nums = new int[]{1, 2, 5, 6, 1};
        int[] removeQueries = new int[]{0, 3, 2, 4, 1};
        long[] expected = new long[]{14L, 7L, 2L, 2L, 0L};

        long[] actual = solution.maximumSegmentSum(nums, removeQueries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,2,11,1], removeQueries = [3,2,1,0]
        // Output: [16,5,3,0]
        int[] nums = new int[]{3, 2, 11, 1};
        int[] removeQueries = new int[]{3, 2, 1, 0};
        long[] expected = new long[]{16L, 5L, 3L, 0L};

        long[] actual = solution.maximumSegmentSum(nums, removeQueries);

        assertArrayEquals(expected, actual);
    }
}
