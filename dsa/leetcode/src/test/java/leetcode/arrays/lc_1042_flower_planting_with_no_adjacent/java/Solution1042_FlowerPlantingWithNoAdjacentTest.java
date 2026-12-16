package leetcode.arrays.lc_1042_flower_planting_with_no_adjacent.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1042_FlowerPlantingWithNoAdjacent}.
 * Problem: Flower Planting With No Adjacent - https://leetcode.com/problems/flower-planting-with-no-adjacent/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1042_FlowerPlantingWithNoAdjacentTest {

    private final Solution1042_FlowerPlantingWithNoAdjacent solution = new Solution1042_FlowerPlantingWithNoAdjacent();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, paths = [[1,2],[2,3],[3,1]]
        // Output: [1,2,3]
        int n = 3;
        int[][] paths = new int[][]{{1, 2}, {2, 3}, {3, 1}};
        int[] expected = new int[]{1, 2, 3};

        int[] actual = solution.gardenNoAdj(n, paths);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, paths = [[1,2],[3,4]]
        // Output: [1,2,1,2]
        int n = 4;
        int[][] paths = new int[][]{{1, 2}, {3, 4}};
        int[] expected = new int[]{1, 2, 1, 2};

        int[] actual = solution.gardenNoAdj(n, paths);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, paths = [[1,2],[2,3],[3,4],[4,1],[1,3],[2,4]]
        // Output: [1,2,3,4]
        int n = 4;
        int[][] paths = new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 1}, {1, 3}, {2, 4}};
        int[] expected = new int[]{1, 2, 3, 4};

        int[] actual = solution.gardenNoAdj(n, paths);

        assertArrayEquals(expected, actual);
    }
}
