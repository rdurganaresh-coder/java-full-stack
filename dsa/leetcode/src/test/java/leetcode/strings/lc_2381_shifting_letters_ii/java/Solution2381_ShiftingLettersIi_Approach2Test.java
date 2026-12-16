package leetcode.strings.lc_2381_shifting_letters_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2381_ShiftingLettersIi_Approach2}.
 * Problem: Shifting Letters II - https://leetcode.com/problems/shifting-letters-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2381_ShiftingLettersIi_Approach2Test {

    private final Solution2381_ShiftingLettersIi_Approach2 solution = new Solution2381_ShiftingLettersIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc", shifts = [[0,1,0],[1,2,1],[0,2,1]]
        // Output: "ace"
        String s = "abc";
        int[][] shifts = new int[][]{{0, 1, 0}, {1, 2, 1}, {0, 2, 1}};
        String expected = "ace";

        String actual = solution.shiftingLetters(s, shifts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "dztz", shifts = [[0,0,0],[1,1,1]]
        // Output: "catz"
        String s = "dztz";
        int[][] shifts = new int[][]{{0, 0, 0}, {1, 1, 1}};
        String expected = "catz";

        String actual = solution.shiftingLetters(s, shifts);

        assertEquals(expected, actual);
    }
}
