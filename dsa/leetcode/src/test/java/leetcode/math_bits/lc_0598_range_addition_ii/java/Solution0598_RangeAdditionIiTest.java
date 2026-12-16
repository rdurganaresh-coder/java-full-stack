package leetcode.math_bits.lc_0598_range_addition_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0598_RangeAdditionIi}.
 * Problem: Range Addition II - https://leetcode.com/problems/range-addition-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0598_RangeAdditionIiTest {

    private final Solution0598_RangeAdditionIi solution = new Solution0598_RangeAdditionIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 3, n = 3, ops = [[2,2],[3,3]]
        // Output: 4
        int m = 3;
        int n = 3;
        int[][] ops = new int[][]{{2, 2}, {3, 3}};
        int expected = 4;

        int actual = solution.maxCount(m, n, ops);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 3, n = 3, ops = [[2,2],[3,3],[3,3],[3,3],[2,2],[3,3],[3,3],[3,3],[2,2],[3,3],[3,3],[3,3]]
        // Output: 4
        int m = 3;
        int n = 3;
        int[][] ops = new int[][]{{2, 2}, {3, 3}, {3, 3}, {3, 3}, {2, 2}, {3, 3}, {3, 3}, {3, 3}, {2, 2}, {3, 3}, {3, 3}, {3, 3}};
        int expected = 4;

        int actual = solution.maxCount(m, n, ops);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  m = 3, n = 3, ops = []
        // Output: 9
        int m = 3;
        int n = 3;
        int[][] ops = new int[][]{};
        int expected = 9;

        int actual = solution.maxCount(m, n, ops);

        assertEquals(expected, actual);
    }
}
