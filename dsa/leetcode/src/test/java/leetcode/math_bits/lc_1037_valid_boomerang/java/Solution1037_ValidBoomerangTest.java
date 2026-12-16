package leetcode.math_bits.lc_1037_valid_boomerang.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1037_ValidBoomerang}.
 * Problem: Valid Boomerang - https://leetcode.com/problems/valid-boomerang/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1037_ValidBoomerangTest {

    private final Solution1037_ValidBoomerang solution = new Solution1037_ValidBoomerang();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,1],[2,3],[3,2]]
        // Output: true
        int[][] pt = new int[][]{{1, 1}, {2, 3}, {3, 2}};
        boolean expected = true;

        boolean actual = solution.isBoomerang(pt);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,1],[2,2],[3,3]]
        // Output: false
        int[][] pt = new int[][]{{1, 1}, {2, 2}, {3, 3}};
        boolean expected = false;

        boolean actual = solution.isBoomerang(pt);

        assertEquals(expected, actual);
    }
}
