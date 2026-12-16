package leetcode.math_bits.lc_0149_max_points_on_a_line.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0149_MaxPointsOnALine}.
 * Problem: Max Points on a Line - https://leetcode.com/problems/max-points-on-a-line/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0149_MaxPointsOnALineTest {

    private final Solution0149_MaxPointsOnALine solution = new Solution0149_MaxPointsOnALine();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,1],[2,2],[3,3]]
        // Output: 3
        int[][] points = new int[][]{{1, 1}, {2, 2}, {3, 3}};
        int expected = 3;

        int actual = solution.maxPoints(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
        // Output: 4
        int[][] points = new int[][]{{1, 1}, {3, 2}, {5, 3}, {4, 1}, {2, 3}, {1, 4}};
        int expected = 4;

        int actual = solution.maxPoints(points);

        assertEquals(expected, actual);
    }
}
