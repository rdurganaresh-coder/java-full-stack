package leetcode.arrays.lc_1503_last_moment_before_all_ants_fall_out_of_a_plank.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank_Approach1}.
 * Problem: Last Moment Before All Ants Fall Out of a Plank - https://leetcode.com/problems/last-moment-before-all-ants-fall-out-of-a-plank/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank_Approach1Test {

    private final Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank_Approach1 solution = new Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, left = [4,3], right = [0,1]
        // Output: 4
        int n = 4;
        int[] left = new int[]{4, 3};
        int[] right = new int[]{0, 1};
        int expected = 4;

        int actual = solution.getLastMoment(n, left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, left = [], right = [0,1,2,3,4,5,6,7]
        // Output: 7
        int n = 7;
        int[] left = new int[]{};
        int[] right = new int[]{0, 1, 2, 3, 4, 5, 6, 7};
        int expected = 7;

        int actual = solution.getLastMoment(n, left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 7, left = [0,1,2,3,4,5,6,7], right = []
        // Output: 7
        int n = 7;
        int[] left = new int[]{0, 1, 2, 3, 4, 5, 6, 7};
        int[] right = new int[]{};
        int expected = 7;

        int actual = solution.getLastMoment(n, left, right);

        assertEquals(expected, actual);
    }
}
