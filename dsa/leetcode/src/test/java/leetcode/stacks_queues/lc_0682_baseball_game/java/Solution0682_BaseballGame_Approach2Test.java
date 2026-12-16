package leetcode.stacks_queues.lc_0682_baseball_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0682_BaseballGame_Approach2}.
 * Problem: Baseball Game - https://leetcode.com/problems/baseball-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0682_BaseballGame_Approach2Test {

    private final Solution0682_BaseballGame_Approach2 solution = new Solution0682_BaseballGame_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ops = ["5","2","C","D","+"]
        // Output: 30
        String[] operations = new String[]{"5", "2", "C", "D", "+"};
        int expected = 30;

        int actual = solution.calPoints(operations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ops = ["5","-2","4","C","D","9","+","+"]
        // Output: 27
        String[] operations = new String[]{"5", "-2", "4", "C", "D", "9", "+", "+"};
        int expected = 27;

        int actual = solution.calPoints(operations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  ops = ["1","C"]
        // Output: 0
        String[] operations = new String[]{"1", "C"};
        int expected = 0;

        int actual = solution.calPoints(operations);

        assertEquals(expected, actual);
    }
}
