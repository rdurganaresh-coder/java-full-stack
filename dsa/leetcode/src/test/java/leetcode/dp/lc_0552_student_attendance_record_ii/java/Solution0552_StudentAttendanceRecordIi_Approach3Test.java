package leetcode.dp.lc_0552_student_attendance_record_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0552_StudentAttendanceRecordIi_Approach3}.
 * Problem: Student Attendance Record II - https://leetcode.com/problems/student-attendance-record-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0552_StudentAttendanceRecordIi_Approach3Test {

    private final Solution0552_StudentAttendanceRecordIi_Approach3 solution = new Solution0552_StudentAttendanceRecordIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 8
        int n = 2;
        int expected = 8;

        int actual = solution.checkRecord(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 3
        int n = 1;
        int expected = 3;

        int actual = solution.checkRecord(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 10101
        // Output: 183236316
        int n = 10101;
        int expected = 183236316;

        int actual = solution.checkRecord(n);

        assertEquals(expected, actual);
    }
}
