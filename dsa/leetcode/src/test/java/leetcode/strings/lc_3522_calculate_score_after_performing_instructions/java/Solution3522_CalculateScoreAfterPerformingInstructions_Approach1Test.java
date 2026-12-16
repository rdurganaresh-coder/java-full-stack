package leetcode.strings.lc_3522_calculate_score_after_performing_instructions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3522_CalculateScoreAfterPerformingInstructions_Approach1}.
 * Problem: Calculate Score After Performing Instructions - https://leetcode.com/problems/calculate-score-after-performing-instructions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3522_CalculateScoreAfterPerformingInstructions_Approach1Test {

    private final Solution3522_CalculateScoreAfterPerformingInstructions_Approach1 solution = new Solution3522_CalculateScoreAfterPerformingInstructions_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  instructions = ["jump","add","add","jump","add","jump"], values = [2,1,3,1,-2,-3]
        // Output: 1
        String[] instructions = new String[]{"jump", "add", "add", "jump", "add", "jump"};
        int[] values = new int[]{2, 1, 3, 1, -2, -3};
        long expected = 1L;

        long actual = solution.calculateScore(instructions, values);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  instructions = ["jump","add","add"], values = [3,1,1]
        // Output: 0
        String[] instructions = new String[]{"jump", "add", "add"};
        int[] values = new int[]{3, 1, 1};
        long expected = 0L;

        long actual = solution.calculateScore(instructions, values);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  instructions = ["jump"], values = [0]
        // Output: 0
        String[] instructions = new String[]{"jump"};
        int[] values = new int[]{0};
        long expected = 0L;

        long actual = solution.calculateScore(instructions, values);

        assertEquals(expected, actual);
    }
}
