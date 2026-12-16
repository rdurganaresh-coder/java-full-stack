package leetcode.strings.lc_0551_student_attendance_record_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0551_StudentAttendanceRecordI_Approach1}.
 * Problem: Student Attendance Record I - https://leetcode.com/problems/student-attendance-record-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0551_StudentAttendanceRecordI_Approach1Test {

    private final Solution0551_StudentAttendanceRecordI_Approach1 solution = new Solution0551_StudentAttendanceRecordI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "PPALLP"
        // Output: true
        String s = "PPALLP";
        boolean expected = true;

        boolean actual = solution.checkRecord(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "PPALLL"
        // Output: false
        String s = "PPALLL";
        boolean expected = false;

        boolean actual = solution.checkRecord(s);

        assertEquals(expected, actual);
    }
}
