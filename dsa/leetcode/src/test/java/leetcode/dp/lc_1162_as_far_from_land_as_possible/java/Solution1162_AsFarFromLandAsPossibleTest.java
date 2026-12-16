package leetcode.dp.lc_1162_as_far_from_land_as_possible.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1162_AsFarFromLandAsPossible}.
 * Problem: As Far from Land as Possible - https://leetcode.com/problems/as-far-from-land-as-possible/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1162_AsFarFromLandAsPossibleTest {

    private final Solution1162_AsFarFromLandAsPossible solution = new Solution1162_AsFarFromLandAsPossible();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,1],[0,0,0],[1,0,1]]
        // Output: 2
        int[][] grid = new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}};
        int expected = 2;

        int actual = solution.maxDistance(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,0],[0,0,0],[0,0,0]]
        // Output: 4
        int[][] grid = new int[][]{{1, 0, 0}, {0, 0, 0}, {0, 0, 0}};
        int expected = 4;

        int actual = solution.maxDistance(grid);

        assertEquals(expected, actual);
    }
}
