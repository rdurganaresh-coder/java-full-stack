package leetcode.strings.lc_3361_shift_distance_between_two_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3361_ShiftDistanceBetweenTwoStrings}.
 * Problem: Shift Distance Between Two Strings - https://leetcode.com/problems/shift-distance-between-two-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3361_ShiftDistanceBetweenTwoStringsTest {

    private final Solution3361_ShiftDistanceBetweenTwoStrings solution = new Solution3361_ShiftDistanceBetweenTwoStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abab", t = "baba", nextCost = [100,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0], previousCost = [1,100,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]
        // Output: 2
        String s = "abab";
        String t = "baba";
        int[] nextCost = new int[]{100, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int[] previousCost = new int[]{1, 100, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        long expected = 2L;

        long actual = solution.shiftDistance(s, t, nextCost, previousCost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leet", t = "code", nextCost = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1], previousCost = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1]
        // Output: 31
        String s = "leet";
        String t = "code";
        int[] nextCost = new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        int[] previousCost = new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        long expected = 31L;

        long actual = solution.shiftDistance(s, t, nextCost, previousCost);

        assertEquals(expected, actual);
    }
}
