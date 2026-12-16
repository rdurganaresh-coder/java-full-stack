package leetcode.math_bits.lc_3283_maximum_number_of_moves_to_kill_all_pawns.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3283_MaximumNumberOfMovesToKillAllPawns}.
 * Problem: Maximum Number of Moves to Kill All Pawns - https://leetcode.com/problems/maximum-number-of-moves-to-kill-all-pawns/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3283_MaximumNumberOfMovesToKillAllPawnsTest {

    private final Solution3283_MaximumNumberOfMovesToKillAllPawns solution = new Solution3283_MaximumNumberOfMovesToKillAllPawns();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  kx = 1, ky = 1, positions = [[0,0]]
        // Output: 4
        int kx = 1;
        int ky = 1;
        int[][] positions = new int[][]{{0, 0}};
        int expected = 4;

        int actual = solution.maxMoves(kx, ky, positions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  kx = 0, ky = 2, positions = [[1,1],[2,2],[3,3]]
        // Output: 8
        int kx = 0;
        int ky = 2;
        int[][] positions = new int[][]{{1, 1}, {2, 2}, {3, 3}};
        int expected = 8;

        int actual = solution.maxMoves(kx, ky, positions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  kx = 0, ky = 0, positions = [[1,2],[2,4]]
        // Output: 3
        int kx = 0;
        int ky = 0;
        int[][] positions = new int[][]{{1, 2}, {2, 4}};
        int expected = 3;

        int actual = solution.maxMoves(kx, ky, positions);

        assertEquals(expected, actual);
    }
}
