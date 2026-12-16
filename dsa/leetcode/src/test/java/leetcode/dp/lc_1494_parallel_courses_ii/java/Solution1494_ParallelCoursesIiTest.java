package leetcode.dp.lc_1494_parallel_courses_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1494_ParallelCoursesIi}.
 * Problem: Parallel Courses II - https://leetcode.com/problems/parallel-courses-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1494_ParallelCoursesIiTest {

    private final Solution1494_ParallelCoursesIi solution = new Solution1494_ParallelCoursesIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, relations = [[2,1],[3,1],[1,4]], k = 2
        // Output: 3
        int n = 4;
        int[][] relations = new int[][]{{2, 1}, {3, 1}, {1, 4}};
        int k = 2;
        int expected = 3;

        int actual = solution.minNumberOfSemesters(n, relations, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, relations = [[2,1],[3,1],[4,1],[1,5]], k = 2
        // Output: 4
        int n = 5;
        int[][] relations = new int[][]{{2, 1}, {3, 1}, {4, 1}, {1, 5}};
        int k = 2;
        int expected = 4;

        int actual = solution.minNumberOfSemesters(n, relations, k);

        assertEquals(expected, actual);
    }
}
