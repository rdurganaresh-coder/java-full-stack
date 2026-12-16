package leetcode.strings.lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid}.
 * Problem: Execution of All Suffix Instructions Staying in a Grid - https://leetcode.com/problems/execution-of-all-suffix-instructions-staying-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGridTest {

    private final Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid solution = new Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, startPos = [0,1], s = "RRDDLU"
        // Output: [1,5,4,3,1,0]
        int n = 3;
        int[] pos = new int[]{0, 1};
        String s = "RRDDLU";
        int[] expected = new int[]{1, 5, 4, 3, 1, 0};

        int[] actual = solution.executeInstructions(n, pos, s);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, startPos = [1,1], s = "LURD"
        // Output: [4,1,0,0]
        int n = 2;
        int[] pos = new int[]{1, 1};
        String s = "LURD";
        int[] expected = new int[]{4, 1, 0, 0};

        int[] actual = solution.executeInstructions(n, pos, s);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1, startPos = [0,0], s = "LRUD"
        // Output: [0,0,0,0]
        int n = 1;
        int[] pos = new int[]{0, 0};
        String s = "LRUD";
        int[] expected = new int[]{0, 0, 0, 0};

        int[] actual = solution.executeInstructions(n, pos, s);

        assertArrayEquals(expected, actual);
    }
}
