package leetcode.binary_search.lc_2024_maximize_the_confusion_of_an_exam.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2024_MaximizeTheConfusionOfAnExam}.
 * Problem: Maximize the Confusion of an Exam - https://leetcode.com/problems/maximize-the-confusion-of-an-exam/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2024_MaximizeTheConfusionOfAnExamTest {

    private final Solution2024_MaximizeTheConfusionOfAnExam solution = new Solution2024_MaximizeTheConfusionOfAnExam();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  answerKey = "TTFF", k = 2
        // Output: 4
        String s = "TTFF";
        int k = 2;
        int expected = 4;

        int actual = solution.maxConsecutiveAnswers(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  answerKey = "TFFT", k = 1
        // Output: 3
        String s = "TFFT";
        int k = 1;
        int expected = 3;

        int actual = solution.maxConsecutiveAnswers(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  answerKey = "TTFTTFTT", k = 1
        // Output: 5
        String s = "TTFTTFTT";
        int k = 1;
        int expected = 5;

        int actual = solution.maxConsecutiveAnswers(s, k);

        assertEquals(expected, actual);
    }
}
