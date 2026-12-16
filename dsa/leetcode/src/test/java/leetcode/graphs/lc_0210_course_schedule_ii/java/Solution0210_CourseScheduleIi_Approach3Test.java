package leetcode.graphs.lc_0210_course_schedule_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0210_CourseScheduleIi_Approach3}.
 * Problem: Course Schedule II - https://leetcode.com/problems/course-schedule-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0210_CourseScheduleIi_Approach3Test {

    private final Solution0210_CourseScheduleIi_Approach3 solution = new Solution0210_CourseScheduleIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numCourses = 2, prerequisites = [[1,0]]
        // Output: [0,1]
        int numCourses = 2;
        int[][] prerequisites = new int[][]{{1, 0}};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.findOrder(numCourses, prerequisites);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
        // Output: [0,2,1,3]
        int numCourses = 4;
        int[][] prerequisites = new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        int[] expected = new int[]{0, 2, 1, 3};

        int[] actual = solution.findOrder(numCourses, prerequisites);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  numCourses = 1, prerequisites = []
        // Output: [0]
        int numCourses = 1;
        int[][] prerequisites = new int[][]{};
        int[] expected = new int[]{0};

        int[] actual = solution.findOrder(numCourses, prerequisites);

        assertArrayEquals(expected, actual);
    }
}
