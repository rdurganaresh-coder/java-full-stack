package leetcode.dp.lc_2019_the_score_of_students_solving_math_expression.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2019_TheScoreOfStudentsSolvingMathExpression}.
 * Problem: The Score of Students Solving Math Expression - https://leetcode.com/problems/the-score-of-students-solving-math-expression/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2019_TheScoreOfStudentsSolvingMathExpressionTest {

    private final Solution2019_TheScoreOfStudentsSolvingMathExpression solution = new Solution2019_TheScoreOfStudentsSolvingMathExpression();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "7+3*1*2", answers = [20,13,42]
        // Output: 7
        String s = "7+3*1*2";
        int[] answers = new int[]{20, 13, 42};
        int expected = 7;

        int actual = solution.scoreOfStudents(s, answers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "3+5*2", answers = [13,0,10,13,13,16,16]
        // Output: 19
        String s = "3+5*2";
        int[] answers = new int[]{13, 0, 10, 13, 13, 16, 16};
        int expected = 19;

        int actual = solution.scoreOfStudents(s, answers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "6+0*1", answers = [12,9,6,4,8,6]
        // Output: 10
        String s = "6+0*1";
        int[] answers = new int[]{12, 9, 6, 4, 8, 6};
        int expected = 10;

        int actual = solution.scoreOfStudents(s, answers);

        assertEquals(expected, actual);
    }
}
