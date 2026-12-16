package leetcode.strings.lc_0848_shifting_letters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0848_ShiftingLetters_Approach1}.
 * Problem: Shifting Letters - https://leetcode.com/problems/shifting-letters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0848_ShiftingLetters_Approach1Test {

    private final Solution0848_ShiftingLetters_Approach1 solution = new Solution0848_ShiftingLetters_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc", shifts = [3,5,9]
        // Output: "rpl"
        String S = "abc";
        int[] shifts = new int[]{3, 5, 9};
        String expected = "rpl";

        String actual = solution.shiftingLetters(S, shifts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaa", shifts = [1,2,3]
        // Output: "gfd"
        String S = "aaa";
        int[] shifts = new int[]{1, 2, 3};
        String expected = "gfd";

        String actual = solution.shiftingLetters(S, shifts);

        assertEquals(expected, actual);
    }
}
