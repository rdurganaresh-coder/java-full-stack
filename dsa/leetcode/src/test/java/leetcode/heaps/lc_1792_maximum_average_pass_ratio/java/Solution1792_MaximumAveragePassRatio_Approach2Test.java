package leetcode.heaps.lc_1792_maximum_average_pass_ratio.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1792_MaximumAveragePassRatio_Approach2}.
 * Problem: Maximum Average Pass Ratio - https://leetcode.com/problems/maximum-average-pass-ratio/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1792_MaximumAveragePassRatio_Approach2Test {

    private final Solution1792_MaximumAveragePassRatio_Approach2 solution = new Solution1792_MaximumAveragePassRatio_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  classes = [[1,2],[3,5],[2,2]], extraStudents = 2
        // Output: 0.78333
        int[][] classes = new int[][]{{1, 2}, {3, 5}, {2, 2}};
        int extraStudents = 2;
        double expected = 0.78333;

        double actual = solution.maxAverageRatio(classes, extraStudents);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  classes = [[2,4],[3,9],[4,5],[2,10]], extraStudents = 4
        // Output: 0.53485
        int[][] classes = new int[][]{{2, 4}, {3, 9}, {4, 5}, {2, 10}};
        int extraStudents = 4;
        double expected = 0.53485;

        double actual = solution.maxAverageRatio(classes, extraStudents);

        assertEquals(expected, actual, 1e-5);
    }
}
