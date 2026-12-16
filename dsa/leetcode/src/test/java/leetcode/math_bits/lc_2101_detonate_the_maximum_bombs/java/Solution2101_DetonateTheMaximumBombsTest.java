package leetcode.math_bits.lc_2101_detonate_the_maximum_bombs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2101_DetonateTheMaximumBombs}.
 * Problem: Detonate the Maximum Bombs - https://leetcode.com/problems/detonate-the-maximum-bombs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2101_DetonateTheMaximumBombsTest {

    private final Solution2101_DetonateTheMaximumBombs solution = new Solution2101_DetonateTheMaximumBombs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bombs = [[2,1,3],[6,1,4]]
        // Output: 2
        int[][] bombs = new int[][]{{2, 1, 3}, {6, 1, 4}};
        int expected = 2;

        int actual = solution.maximumDetonation(bombs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bombs = [[1,1,5],[10,10,5]]
        // Output: 1
        int[][] bombs = new int[][]{{1, 1, 5}, {10, 10, 5}};
        int expected = 1;

        int actual = solution.maximumDetonation(bombs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  bombs = [[1,2,3],[2,3,1],[3,4,2],[4,5,3],[5,6,4]]
        // Output: 5
        int[][] bombs = new int[][]{{1, 2, 3}, {2, 3, 1}, {3, 4, 2}, {4, 5, 3}, {5, 6, 4}};
        int expected = 5;

        int actual = solution.maximumDetonation(bombs);

        assertEquals(expected, actual);
    }
}
