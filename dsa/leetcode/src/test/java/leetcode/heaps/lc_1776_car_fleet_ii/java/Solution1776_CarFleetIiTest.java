package leetcode.heaps.lc_1776_car_fleet_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1776_CarFleetIi}.
 * Problem: Car Fleet II - https://leetcode.com/problems/car-fleet-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1776_CarFleetIiTest {

    private final Solution1776_CarFleetIi solution = new Solution1776_CarFleetIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cars = [[1,2],[2,1],[4,3],[7,2]]
        // Output: [1.00000,-1.00000,3.00000,-1.00000]
        int[][] cars = new int[][]{{1, 2}, {2, 1}, {4, 3}, {7, 2}};
        double[] expected = new double[]{1.0, -1.0, 3.0, -1.0};

        double[] actual = solution.getCollisionTimes(cars);

        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cars = [[3,4],[5,4],[6,3],[9,1]]
        // Output: [2.00000,1.00000,1.50000,-1.00000]
        int[][] cars = new int[][]{{3, 4}, {5, 4}, {6, 3}, {9, 1}};
        double[] expected = new double[]{2.0, 1.0, 1.5, -1.0};

        double[] actual = solution.getCollisionTimes(cars);

        assertArrayEquals(expected, actual, 1e-5);
    }
}
