package leetcode.stacks_queues.lc_0150_evaluate_reverse_polish_notation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0150_EvaluateReversePolishNotation}.
 * Problem: Evaluate Reverse Polish Notation - https://leetcode.com/problems/evaluate-reverse-polish-notation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0150_EvaluateReversePolishNotationTest {

    private final Solution0150_EvaluateReversePolishNotation solution = new Solution0150_EvaluateReversePolishNotation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tokens = ["2","1","+","3","*"]
        // Output: 9
        String[] tokens = new String[]{"2", "1", "+", "3", "*"};
        int expected = 9;

        int actual = solution.evalRPN(tokens);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tokens = ["4","13","5","/","+"]
        // Output: 6
        String[] tokens = new String[]{"4", "13", "5", "/", "+"};
        int expected = 6;

        int actual = solution.evalRPN(tokens);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  tokens = ["10","6","9","3","+","-11","*","/","*","17","+","5","+"]
        // Output: 22
        String[] tokens = new String[]{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"};
        int expected = 22;

        int actual = solution.evalRPN(tokens);

        assertEquals(expected, actual);
    }
}
