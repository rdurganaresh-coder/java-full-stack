package leetcode.dp.lc_0120_triangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0120_Triangle}.
 * Problem: Triangle - https://leetcode.com/problems/triangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0120_TriangleTest {

    private final Solution0120_Triangle solution = new Solution0120_Triangle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
        // Output: 11
        List<List<Integer>> triangle = new ArrayList<>(List.of(List.of(2), List.of(3, 4), List.of(6, 5, 7), List.of(4, 1, 8, 3)));
        int expected = 11;

        int actual = solution.minimumTotal(triangle);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  triangle = [[-10]]
        // Output: -10
        List<List<Integer>> triangle = new ArrayList<>(List.of(List.of(-10)));
        int expected = -10;

        int actual = solution.minimumTotal(triangle);

        assertEquals(expected, actual);
    }
}
