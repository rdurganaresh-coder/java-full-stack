package leetcode.dp.lc_2742_painting_the_walls.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2742_PaintingTheWalls_Approach2}.
 * Problem: Painting the Walls - https://leetcode.com/problems/painting-the-walls/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2742_PaintingTheWalls_Approach2Test {

    private final Solution2742_PaintingTheWalls_Approach2 solution = new Solution2742_PaintingTheWalls_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cost = [1,2,3,2], time = [1,2,3,2]
        // Output: 3
        int[] cost = new int[]{1, 2, 3, 2};
        int[] time = new int[]{1, 2, 3, 2};
        int expected = 3;

        int actual = solution.paintWalls(cost, time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cost = [2,3,4,2], time = [1,1,1,1]
        // Output: 4
        int[] cost = new int[]{2, 3, 4, 2};
        int[] time = new int[]{1, 1, 1, 1};
        int expected = 4;

        int actual = solution.paintWalls(cost, time);

        assertEquals(expected, actual);
    }
}
