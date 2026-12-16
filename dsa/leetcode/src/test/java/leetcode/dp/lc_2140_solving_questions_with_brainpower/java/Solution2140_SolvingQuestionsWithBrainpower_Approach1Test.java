package leetcode.dp.lc_2140_solving_questions_with_brainpower.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2140_SolvingQuestionsWithBrainpower_Approach1}.
 * Problem: Solving Questions With Brainpower - https://leetcode.com/problems/solving-questions-with-brainpower/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2140_SolvingQuestionsWithBrainpower_Approach1Test {

    private final Solution2140_SolvingQuestionsWithBrainpower_Approach1 solution = new Solution2140_SolvingQuestionsWithBrainpower_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  questions = [[3,2],[4,3],[4,4],[2,5]]
        // Output: 5
        int[][] questions = new int[][]{{3, 2}, {4, 3}, {4, 4}, {2, 5}};
        long expected = 5L;

        long actual = solution.mostPoints(questions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  questions = [[1,1],[2,2],[3,3],[4,4],[5,5]]
        // Output: 7
        int[][] questions = new int[][]{{1, 1}, {2, 2}, {3, 3}, {4, 4}, {5, 5}};
        long expected = 7L;

        long actual = solution.mostPoints(questions);

        assertEquals(expected, actual);
    }
}
