package leetcode.trees.lc_0699_falling_squares.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0699_FallingSquares_Approach2}.
 * Problem: Falling Squares - https://leetcode.com/problems/falling-squares/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0699_FallingSquares_Approach2Test {

    private final Solution0699_FallingSquares_Approach2 solution = new Solution0699_FallingSquares_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  positions = [[1,2],[2,3],[6,1]]
        // Output: [2,5,5]
        int[][] positions = new int[][]{{1, 2}, {2, 3}, {6, 1}};
        List<Integer> expected = List.of(2, 5, 5);

        List<Integer> actual = solution.fallingSquares(positions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  positions = [[100,100],[200,100]]
        // Output: [100,100]
        int[][] positions = new int[][]{{100, 100}, {200, 100}};
        List<Integer> expected = List.of(100, 100);

        List<Integer> actual = solution.fallingSquares(positions);

        assertEquals(expected, actual);
    }
}
