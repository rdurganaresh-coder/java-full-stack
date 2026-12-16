package leetcode.graphs.lc_0207_course_schedule.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0207_CourseSchedule_Approach1}.
 * Problem: Course Schedule - https://leetcode.com/problems/course-schedule/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0207_CourseSchedule_Approach1Test {

    private final Solution0207_CourseSchedule_Approach1 solution = new Solution0207_CourseSchedule_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numCourses = 2, prerequisites = [[1,0]]
        // Output: true
        int numCourses = 2;
        int[][] prerequisites = new int[][]{{1, 0}};
        boolean expected = true;

        boolean actual = solution.canFinish(numCourses, prerequisites);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numCourses = 2, prerequisites = [[1,0],[0,1]]
        // Output: false
        int numCourses = 2;
        int[][] prerequisites = new int[][]{{1, 0}, {0, 1}};
        boolean expected = false;

        boolean actual = solution.canFinish(numCourses, prerequisites);

        assertEquals(expected, actual);
    }
}
