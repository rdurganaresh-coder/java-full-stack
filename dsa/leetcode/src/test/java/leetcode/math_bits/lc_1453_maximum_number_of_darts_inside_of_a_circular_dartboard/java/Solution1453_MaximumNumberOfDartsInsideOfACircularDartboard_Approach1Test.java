package leetcode.math_bits.lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1}.
 * Problem: Maximum Number of Darts Inside of a Circular Dartboard - https://leetcode.com/problems/maximum-number-of-darts-inside-of-a-circular-dartboard/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1Test {

    private final Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1 solution = new Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  darts = [[-2,0],[2,0],[0,2],[0,-2]], r = 2
        // Output: 4
        int[][] darts = new int[][]{{-2, 0}, {2, 0}, {0, 2}, {0, -2}};
        int r = 2;
        int expected = 4;

        int actual = solution.numPoints(darts, r);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  darts = [[-3,0],[3,0],[2,6],[5,4],[0,9],[7,8]], r = 5
        // Output: 5
        int[][] darts = new int[][]{{-3, 0}, {3, 0}, {2, 6}, {5, 4}, {0, 9}, {7, 8}};
        int r = 5;
        int expected = 5;

        int actual = solution.numPoints(darts, r);

        assertEquals(expected, actual);
    }
}
