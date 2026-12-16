package leetcode.arrays.lc_1450_number_of_students_doing_homework_at_a_given_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTime}.
 * Problem: Number of Students Doing Homework at a Given Time - https://leetcode.com/problems/number-of-students-doing-homework-at-a-given-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTimeTest {

    private final Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTime solution = new Solution1450_NumberOfStudentsDoingHomeworkAtAGivenTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  startTime = [1,2,3], endTime = [3,2,7], queryTime = 4
        // Output: 1
        int[] startTime = new int[]{1, 2, 3};
        int[] endTime = new int[]{3, 2, 7};
        int queryTime = 4;
        int expected = 1;

        int actual = solution.busyStudent(startTime, endTime, queryTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  startTime = [4], endTime = [4], queryTime = 4
        // Output: 1
        int[] startTime = new int[]{4};
        int[] endTime = new int[]{4};
        int queryTime = 4;
        int expected = 1;

        int actual = solution.busyStudent(startTime, endTime, queryTime);

        assertEquals(expected, actual);
    }
}
