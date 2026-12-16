package leetcode.dp.lc_0118_pascal_s_triangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0118_PascalSTriangle_Approach2}.
 * Problem: Pascal's Triangle - https://leetcode.com/problems/pascals-triangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0118_PascalSTriangle_Approach2Test {

    private final Solution0118_PascalSTriangle_Approach2 solution = new Solution0118_PascalSTriangle_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numRows = 5
        // Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
        int numRows = 5;
        List<List<Integer>> expected = List.of(List.of(1), List.of(1, 1), List.of(1, 2, 1), List.of(1, 3, 3, 1), List.of(1, 4, 6, 4, 1));

        List<List<Integer>> actual = solution.generate(numRows);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numRows = 1
        // Output: [[1]]
        int numRows = 1;
        List<List<Integer>> expected = List.of(List.of(1));

        List<List<Integer>> actual = solution.generate(numRows);

        assertEquals(expected, actual);
    }
}
