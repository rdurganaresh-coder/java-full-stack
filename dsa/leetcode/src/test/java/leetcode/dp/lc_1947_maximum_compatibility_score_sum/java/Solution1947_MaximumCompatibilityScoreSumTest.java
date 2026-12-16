package leetcode.dp.lc_1947_maximum_compatibility_score_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1947_MaximumCompatibilityScoreSum}.
 * Problem: Maximum Compatibility Score Sum - https://leetcode.com/problems/maximum-compatibility-score-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1947_MaximumCompatibilityScoreSumTest {

    private final Solution1947_MaximumCompatibilityScoreSum solution = new Solution1947_MaximumCompatibilityScoreSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  students = [[1,1,0],[1,0,1],[0,0,1]], mentors = [[1,0,0],[0,0,1],[1,1,0]]
        // Output: 8
        int[][] students = new int[][]{{1, 1, 0}, {1, 0, 1}, {0, 0, 1}};
        int[][] mentors = new int[][]{{1, 0, 0}, {0, 0, 1}, {1, 1, 0}};
        int expected = 8;

        int actual = solution.maxCompatibilitySum(students, mentors);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  students = [[0,0],[0,0],[0,0]], mentors = [[1,1],[1,1],[1,1]]
        // Output: 0
        int[][] students = new int[][]{{0, 0}, {0, 0}, {0, 0}};
        int[][] mentors = new int[][]{{1, 1}, {1, 1}, {1, 1}};
        int expected = 0;

        int actual = solution.maxCompatibilitySum(students, mentors);

        assertEquals(expected, actual);
    }
}
