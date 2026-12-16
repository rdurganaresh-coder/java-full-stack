package leetcode.dp.lc_1349_maximum_students_taking_exam.java;

// Problem: Maximum Students Taking Exam
// Approach 1/2: Dynamic Programming with Bitmasking (State Compression)
// Source: https://leetcode.com/problems/maximum-students-taking-exam/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1349 - Maximum Students Taking Exam (Hard)
 *
 * Given a m * n matrix seats  that represent seats distributions in a classroom. If a seat is broken, it is
 * denoted by '#' character otherwise it is denoted by a '.' character.
 *
 * Students can see the answers of those sitting next to the left, right, upper left and upper right, but he
 * cannot see the answers of the student sitting directly in front or behind him. Return the maximum number
 * of students that can take the exam together without any cheating being possible.
 *
 * Students must be placed in seats in good condition.
 *
 * Example 1:
 *
 * Input: seats = [["#",".","#","#",".","#"],
 *                 [".","#","#","#","#","."],
 *                 ["#",".","#","#",".","#"]]
 * Output: 4
 * Explanation: Teacher can place 4 students in available seats so they don't cheat on the exam.
 *
 * Example 2:
 *
 * Input: seats = [[".","#"],
 *                 ["#","#"],
 *                 ["#","."],
 *                 ["#","#"],
 *                 [".","#"]]
 * Output: 3
 * Explanation: Place all students in available seats.
 *
 * Example 3:
 *
 * Input: seats = [["#",".",".",".","#"],
 *                 [".","#",".","#","."],
 *                 [".",".","#",".","."],
 *                 [".","#",".","#","."],
 *                 ["#",".",".",".","#"]]
 * Output: 10
 * Explanation: Place students in available seats in column 1, 3 and 5.
 *
 * Constraints:
 *
 * - seats contains only characters '.' and'#'.
 *
 * - m == seats.length
 *
 * - n == seats[i].length
 *
 * - 1 <= m <= 8
 *
 * - 1 <= n <= 8
 */
public class Solution1349_MaximumStudentsTakingExam_Approach1 {
    public int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;

        int[] broken = new int[m];

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (seats[r][c] == '#') {
                    broken[r] |= 1 << c;
                }
            }
        }

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int r = 0; r < m; r++) {
            int[] nextDp = new int[1 << n];
            Arrays.fill(nextDp, -1);

            for (int curr = 0; curr < (1 << n); curr++) {
                if ((curr & broken[r]) != 0)
                    continue;

                if ((curr & (curr >> 1)) != 0)
                    continue;

                int students = Integer.bitCount(curr);

                for (int prev = 0; prev < (1 << n); prev++) {
                    if (dp[prev] == -1)
                        continue;

                    if ((curr & (prev >> 1)) != 0)
                        continue;

                    if ((curr & (prev << 1)) != 0)
                        continue;

                    nextDp[curr] = Math.max(
                        nextDp[curr],
                        dp[prev] + students
                    );
                }
            }

            dp = nextDp;
        }

        int answer = 0;

        for (int value : dp) {
            answer = Math.max(answer, value);
        }

        return answer;
    }
}
