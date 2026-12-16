package leetcode.matrix.lc_1926_nearest_exit_from_entrance_in_maze.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1926_NearestExitFromEntranceInMaze}.
 * Problem: Nearest Exit from Entrance in Maze - https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1926_NearestExitFromEntranceInMazeTest {

    private final Solution1926_NearestExitFromEntranceInMaze solution = new Solution1926_NearestExitFromEntranceInMaze();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  maze = [["+","+",".","+"],[".",".",".","+"],["+","+","+","."]], entrance = [1,2]
        // Output: 1
        char[][] maze = new char[][]{{'+', '+', '.', '+'}, {'.', '.', '.', '+'}, {'+', '+', '+', '.'}};
        int[] entrance = new int[]{1, 2};
        int expected = 1;

        int actual = solution.nearestExit(maze, entrance);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  maze = [["+","+","+"],[".",".","."],["+","+","+"]], entrance = [1,0]
        // Output: 2
        char[][] maze = new char[][]{{'+', '+', '+'}, {'.', '.', '.'}, {'+', '+', '+'}};
        int[] entrance = new int[]{1, 0};
        int expected = 2;

        int actual = solution.nearestExit(maze, entrance);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  maze = [[".","+"]], entrance = [0,0]
        // Output: -1
        char[][] maze = new char[][]{{'.', '+'}};
        int[] entrance = new int[]{0, 0};
        int expected = -1;

        int actual = solution.nearestExit(maze, entrance);

        assertEquals(expected, actual);
    }
}
