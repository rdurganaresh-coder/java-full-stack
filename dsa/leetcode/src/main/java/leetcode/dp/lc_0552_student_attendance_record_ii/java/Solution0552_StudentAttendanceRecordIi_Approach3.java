package leetcode.dp.lc_0552_student_attendance_record_ii.java;

// Problem: Student Attendance Record II
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/student-attendance-record-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #552 - Student Attendance Record II (Hard)
 *
 * An attendance record for a student can be represented as a string where each character signifies whether
 * the student was absent, late, or present on that day. The record only contains the following three
 * characters:
 *
 * - 'A': Absent.
 *
 * - 'L': Late.
 *
 * - 'P': Present.
 *
 * Any student is eligible for an attendance award if they meet both of the following criteria:
 *
 * - The student was absent ('A') for strictly fewer than 2 days total.
 *
 * - The student was never late ('L') for 3 or more consecutive days.
 *
 * Given an integer n, return the number of possible attendance records of length n that make a student
 * eligible for an attendance award. The answer may be very large, so return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 2
 * Output: 8
 * Explanation: There are 8 records with length 2 that are eligible for an award:
 * "PP", "AP", "PA", "LP", "PL", "AL", "LA", "LL"
 * Only "AA" is not eligible because there are 2 absences (there need to be fewer than 2).
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: 3
 *
 * Example 3:
 *
 * Input: n = 10101
 * Output: 183236316
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 */
public class Solution0552_StudentAttendanceRecordIi_Approach3 {

    public int checkRecord(int n) {
        int MOD = 1000000007;
        // Cache to store current sub-problem results.
        int[][] dpCurrState = new int[2][3];
        // Cache to store next sub-problem results.
        int[][] dpNextState = new int[2][3];

        // Base case: there is 1 string of length 0 with zero 'A' and zero 'L'.
        dpCurrState[0][0] = 1;

        // Iterate on smaller sub-problems and use the current smaller sub-problem
        // to generate results for bigger sub-problems.
        for (int len = 0; len < n; ++len) {
            for (int totalAbsences = 0; totalAbsences <= 1; ++totalAbsences) {
                for (
                    int consecutiveLates = 0;
                    consecutiveLates <= 2;
                    ++consecutiveLates
                ) {
                    // Store the count when 'P' is chosen.
                    dpNextState[totalAbsences][0] =
                        (dpNextState[totalAbsences][0] +
                            dpCurrState[totalAbsences][consecutiveLates]) %
                        MOD;
                    // Store the count when 'A' is chosen.
                    if (totalAbsences < 1) {
                        dpNextState[totalAbsences + 1][0] =
                            (dpNextState[totalAbsences + 1][0] +
                                dpCurrState[totalAbsences][consecutiveLates]) %
                            MOD;
                    }
                    // Store the count when 'L' is chosen.
                    if (consecutiveLates < 2) {
                        dpNextState[totalAbsences][consecutiveLates + 1] =
                            (dpNextState[totalAbsences][consecutiveLates + 1] +
                                dpCurrState[totalAbsences][consecutiveLates]) %
                            MOD;
                    }
                }
            }

            // Next state sub-problems will become current state sub-problems in the next iteration.
            System.arraycopy(
                dpNextState,
                0,
                dpCurrState,
                0,
                dpCurrState.length
            );
            // Next state sub-problem results will reset to zero.
            dpNextState = new int[2][3];
        }

        // Sum up the counts for all combinations of length 'n' with different absent and late counts.
        int count = 0;
        for (int totalAbsences = 0; totalAbsences <= 1; ++totalAbsences) {
            for (
                int consecutiveLates = 0;
                consecutiveLates <= 2;
                ++consecutiveLates
            ) {
                count = (count + dpCurrState[totalAbsences][consecutiveLates]) %
                MOD;
            }
        }
        return count;
    }
}
