package leetcode.dp.lc_0773_sliding_puzzle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0773_SlidingPuzzle_Approach3}.
 * Problem: Sliding Puzzle - https://leetcode.com/problems/sliding-puzzle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0773_SlidingPuzzle_Approach3Test {

    private final Solution0773_SlidingPuzzle_Approach3 solution = new Solution0773_SlidingPuzzle_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = [[1,2,3],[4,0,5]]
        // Output: 1
        int[][] b = new int[][]{{1, 2, 3}, {4, 0, 5}};
        int expected = 1;

        int actual = solution.slidingPuzzle(b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = [[1,2,3],[5,4,0]]
        // Output: -1
        int[][] b = new int[][]{{1, 2, 3}, {5, 4, 0}};
        int expected = -1;

        int actual = solution.slidingPuzzle(b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  board = [[4,1,2],[5,0,3]]
        // Output: 5
        int[][] b = new int[][]{{4, 1, 2}, {5, 0, 3}};
        int expected = 5;

        int actual = solution.slidingPuzzle(b);

        assertEquals(expected, actual);
    }
}
