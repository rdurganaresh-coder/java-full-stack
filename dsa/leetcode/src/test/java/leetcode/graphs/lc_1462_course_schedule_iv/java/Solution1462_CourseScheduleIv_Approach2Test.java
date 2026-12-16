package leetcode.graphs.lc_1462_course_schedule_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1462_CourseScheduleIv_Approach2}.
 * Problem: Course Schedule IV - https://leetcode.com/problems/course-schedule-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1462_CourseScheduleIv_Approach2Test {

    private final Solution1462_CourseScheduleIv_Approach2 solution = new Solution1462_CourseScheduleIv_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numCourses = 2, prerequisites = [[1,0]], queries = [[0,1],[1,0]]
        // Output: [false,true]
        int numCourses = 2;
        int[][] prerequisites = new int[][]{{1, 0}};
        int[][] queries = new int[][]{{0, 1}, {1, 0}};
        List<Boolean> expected = List.of(false, true);

        List<Boolean> actual = solution.checkIfPrerequisite(numCourses, prerequisites, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numCourses = 2, prerequisites = [], queries = [[1,0],[0,1]]
        // Output: [false,false]
        int numCourses = 2;
        int[][] prerequisites = new int[][]{};
        int[][] queries = new int[][]{{1, 0}, {0, 1}};
        List<Boolean> expected = List.of(false, false);

        List<Boolean> actual = solution.checkIfPrerequisite(numCourses, prerequisites, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  numCourses = 3, prerequisites = [[1,2],[1,0],[2,0]], queries = [[1,0],[1,2]]
        // Output: [true,true]
        int numCourses = 3;
        int[][] prerequisites = new int[][]{{1, 2}, {1, 0}, {2, 0}};
        int[][] queries = new int[][]{{1, 0}, {1, 2}};
        List<Boolean> expected = List.of(true, true);

        List<Boolean> actual = solution.checkIfPrerequisite(numCourses, prerequisites, queries);

        assertEquals(expected, actual);
    }
}
