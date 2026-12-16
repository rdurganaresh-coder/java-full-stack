package leetcode.heaps.lc_3081_replace_question_marks_in_string_to_minimize_its_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue}.
 * Problem: Replace Question Marks in String to Minimize Its Value - https://leetcode.com/problems/replace-question-marks-in-string-to-minimize-its-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValueTest {

    private final Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue solution = new Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "???"
        // Output: "abc"
        String s = "???";
        String expected = "abc";

        String actual = solution.minimizeStringValue(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a?a?"
        // Output: "abac"
        String s = "a?a?";
        String expected = "abac";

        String actual = solution.minimizeStringValue(s);

        assertEquals(expected, actual);
    }
}
