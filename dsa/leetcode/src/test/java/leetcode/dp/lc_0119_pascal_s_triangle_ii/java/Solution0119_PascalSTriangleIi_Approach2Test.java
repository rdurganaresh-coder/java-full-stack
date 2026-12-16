package leetcode.dp.lc_0119_pascal_s_triangle_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0119_PascalSTriangleIi_Approach2}.
 * Problem: Pascal's Triangle II - https://leetcode.com/problems/pascals-triangle-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0119_PascalSTriangleIi_Approach2Test {

    private final Solution0119_PascalSTriangleIi_Approach2 solution = new Solution0119_PascalSTriangleIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rowIndex = 3
        // Output: [1,3,3,1]
        int rowIndex = 3;
        List<Integer> expected = List.of(1, 3, 3, 1);

        List<Integer> actual = solution.getRow(rowIndex);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rowIndex = 0
        // Output: [1]
        int rowIndex = 0;
        List<Integer> expected = List.of(1);

        List<Integer> actual = solution.getRow(rowIndex);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rowIndex = 1
        // Output: [1,1]
        int rowIndex = 1;
        List<Integer> expected = List.of(1, 1);

        List<Integer> actual = solution.getRow(rowIndex);

        assertEquals(expected, actual);
    }
}
