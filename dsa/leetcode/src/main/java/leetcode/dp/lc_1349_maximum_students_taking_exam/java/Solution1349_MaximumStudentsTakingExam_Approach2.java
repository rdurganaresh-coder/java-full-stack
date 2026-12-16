package leetcode.dp.lc_1349_maximum_students_taking_exam.java;

// Problem: Maximum Students Taking Exam
// Approach 2/2: 1349. Maximum Students Taking Exam solution in java, 📈 1ms solution, Beats 99%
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
public class Solution1349_MaximumStudentsTakingExam_Approach2 {
    private Integer[][] f;
    private int n;
    private int[] ss;

    public int maxStudents(char[][] seats) {
        int m = seats.length;
        n = seats[0].length;
        ss = new int[m];
        f = new Integer[1 << n][m];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (seats[i][j] == '.') 
                    ss[i] |= 1 << j;
            }
        }
        return dfs(ss[0], 0);
    }

    private int dfs(int seat, int i) {
        if (f[seat][i] != null) 
            return f[seat][i];
        int ans = 0;
        for (int mask = 0; mask < 1 << n; ++mask) {
            if ((seat | mask) != seat || (mask & (mask << 1)) != 0) 
                continue;
            int cnt = Integer.bitCount(mask);
            if (i == ss.length - 1) 
                ans = Math.max(ans, cnt);
            else {
                int nxt = ss[i + 1];
                nxt &= ~(mask << 1);
                nxt &= ~(mask >> 1);
                ans = Math.max(ans, cnt + dfs(nxt, i + 1));
            }
        }
        return f[seat][i] = ans;
    }
}
