package leetcode.math_bits.lc_0789_escape_the_ghosts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0789_EscapeTheGhosts_Approach1}.
 * Problem: Escape The Ghosts - https://leetcode.com/problems/escape-the-ghosts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0789_EscapeTheGhosts_Approach1Test {

    private final Solution0789_EscapeTheGhosts_Approach1 solution = new Solution0789_EscapeTheGhosts_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ghosts = [[1,0],[0,3]], target = [0,1]
        // Output: true
        int[][] ghosts = new int[][]{{1, 0}, {0, 3}};
        int[] target = new int[]{0, 1};
        boolean expected = true;

        boolean actual = solution.escapeGhosts(ghosts, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ghosts = [[1,0]], target = [2,0]
        // Output: false
        int[][] ghosts = new int[][]{{1, 0}};
        int[] target = new int[]{2, 0};
        boolean expected = false;

        boolean actual = solution.escapeGhosts(ghosts, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  ghosts = [[2,0]], target = [1,0]
        // Output: false
        int[][] ghosts = new int[][]{{2, 0}};
        int[] target = new int[]{1, 0};
        boolean expected = false;

        boolean actual = solution.escapeGhosts(ghosts, target);

        assertEquals(expected, actual);
    }
}
