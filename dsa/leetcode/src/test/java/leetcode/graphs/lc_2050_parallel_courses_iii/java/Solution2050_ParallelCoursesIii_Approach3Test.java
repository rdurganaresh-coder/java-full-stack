package leetcode.graphs.lc_2050_parallel_courses_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2050_ParallelCoursesIii_Approach3}.
 * Problem: Parallel Courses III - https://leetcode.com/problems/parallel-courses-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2050_ParallelCoursesIii_Approach3Test {

    private final Solution2050_ParallelCoursesIii_Approach3 solution = new Solution2050_ParallelCoursesIii_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, relations = [[1,3],[2,3]], time = [3,2,5]
        // Output: 8
        int n = 3;
        int[][] relations = new int[][]{{1, 3}, {2, 3}};
        int[] time = new int[]{3, 2, 5};
        int expected = 8;

        int actual = solution.minimumTime(n, relations, time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, relations = [[1,5],[2,5],[3,5],[3,4],[4,5]], time = [1,2,3,4,5]
        // Output: 12
        int n = 5;
        int[][] relations = new int[][]{{1, 5}, {2, 5}, {3, 5}, {3, 4}, {4, 5}};
        int[] time = new int[]{1, 2, 3, 4, 5};
        int expected = 12;

        int actual = solution.minimumTime(n, relations, time);

        assertEquals(expected, actual);
    }
}
