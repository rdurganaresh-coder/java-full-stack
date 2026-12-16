package leetcode.heaps.lc_0630_course_schedule_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0630_CourseScheduleIii}.
 * Problem: Course Schedule III - https://leetcode.com/problems/course-schedule-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0630_CourseScheduleIiiTest {

    private final Solution0630_CourseScheduleIii solution = new Solution0630_CourseScheduleIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  courses = [[100,200],[200,1300],[1000,1250],[2000,3200]]
        // Output: 3
        int[][] courses = new int[][]{{100, 200}, {200, 1300}, {1000, 1250}, {2000, 3200}};
        int expected = 3;

        int actual = solution.scheduleCourse(courses);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  courses = [[1,2]]
        // Output: 1
        int[][] courses = new int[][]{{1, 2}};
        int expected = 1;

        int actual = solution.scheduleCourse(courses);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  courses = [[3,2],[4,3]]
        // Output: 0
        int[][] courses = new int[][]{{3, 2}, {4, 3}};
        int expected = 0;

        int actual = solution.scheduleCourse(courses);

        assertEquals(expected, actual);
    }
}
