package leetcode.math_bits.lc_0447_number_of_boomerangs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0447_NumberOfBoomerangs}.
 * Problem: Number of Boomerangs - https://leetcode.com/problems/number-of-boomerangs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0447_NumberOfBoomerangsTest {

    private final Solution0447_NumberOfBoomerangs solution = new Solution0447_NumberOfBoomerangs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[0,0],[1,0],[2,0]]
        // Output: 2
        int[][] points = new int[][]{{0, 0}, {1, 0}, {2, 0}};
        int expected = 2;

        int actual = solution.numberOfBoomerangs(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,1],[2,2],[3,3]]
        // Output: 2
        int[][] points = new int[][]{{1, 1}, {2, 2}, {3, 3}};
        int expected = 2;

        int actual = solution.numberOfBoomerangs(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  points = [[1,1]]
        // Output: 0
        int[][] points = new int[][]{{1, 1}};
        int expected = 0;

        int actual = solution.numberOfBoomerangs(points);

        assertEquals(expected, actual);
    }
}
