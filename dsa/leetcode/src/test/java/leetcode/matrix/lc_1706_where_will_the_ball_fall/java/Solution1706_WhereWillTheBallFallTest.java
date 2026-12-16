package leetcode.matrix.lc_1706_where_will_the_ball_fall.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1706_WhereWillTheBallFall}.
 * Problem: Where Will the Ball Fall - https://leetcode.com/problems/where-will-the-ball-fall/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1706_WhereWillTheBallFallTest {

    private final Solution1706_WhereWillTheBallFall solution = new Solution1706_WhereWillTheBallFall();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,1,1,-1,-1],[1,1,1,-1,-1],[-1,-1,-1,1,1],[1,1,1,1,-1],[-1,-1,-1,-1,-1]]
        // Output: [1,-1,-1,-1,-1]
        int[][] grid = new int[][]{{1, 1, 1, -1, -1}, {1, 1, 1, -1, -1}, {-1, -1, -1, 1, 1}, {1, 1, 1, 1, -1}, {-1, -1, -1, -1, -1}};
        int[] expected = new int[]{1, -1, -1, -1, -1};

        int[] actual = solution.findBall(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[-1]]
        // Output: [-1]
        int[][] grid = new int[][]{{-1}};
        int[] expected = new int[]{-1};

        int[] actual = solution.findBall(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,1,1,1,1],[-1,-1,-1,-1,-1,-1],[1,1,1,1,1,1],[-1,-1,-1,-1,-1,-1]]
        // Output: [0,1,2,3,4,-1]
        int[][] grid = new int[][]{{1, 1, 1, 1, 1, 1}, {-1, -1, -1, -1, -1, -1}, {1, 1, 1, 1, 1, 1}, {-1, -1, -1, -1, -1, -1}};
        int[] expected = new int[]{0, 1, 2, 3, 4, -1};

        int[] actual = solution.findBall(grid);

        assertArrayEquals(expected, actual);
    }
}
