package leetcode.dp.lc_3414_maximum_score_of_non_overlapping_intervals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2}.
 * Problem: Maximum Score of Non-overlapping Intervals - https://leetcode.com/problems/maximum-score-of-non-overlapping-intervals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2Test {

    private final Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2 solution = new Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[1,3,2],[4,5,2],[1,5,5],[6,9,3],[6,7,1],[8,9,1]]
        // Output: [2,3]
        List<List<Integer>> intervals = new ArrayList<>(List.of(List.of(1, 3, 2), List.of(4, 5, 2), List.of(1, 5, 5), List.of(6, 9, 3), List.of(6, 7, 1), List.of(8, 9, 1)));
        int[] expected = new int[]{2, 3};

        int[] actual = solution.maximumWeight(intervals);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[5,8,1],[6,7,7],[4,7,3],[9,10,6],[7,8,2],[11,14,3],[3,5,5]]
        // Output: [1,3,5,6]
        List<List<Integer>> intervals = new ArrayList<>(List.of(List.of(5, 8, 1), List.of(6, 7, 7), List.of(4, 7, 3), List.of(9, 10, 6), List.of(7, 8, 2), List.of(11, 14, 3), List.of(3, 5, 5)));
        int[] expected = new int[]{1, 3, 5, 6};

        int[] actual = solution.maximumWeight(intervals);

        assertArrayEquals(expected, actual);
    }
}
