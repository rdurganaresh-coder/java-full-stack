package leetcode.math_bits.lc_1840_maximum_building_height.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1840_MaximumBuildingHeight_Approach2}.
 * Problem: Maximum Building Height - https://leetcode.com/problems/maximum-building-height/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1840_MaximumBuildingHeight_Approach2Test {

    private final Solution1840_MaximumBuildingHeight_Approach2 solution = new Solution1840_MaximumBuildingHeight_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, restrictions = [[2,1],[4,1]]
        // Output: 2
        int num = 5;
        int[][] restrictions = new int[][]{{2, 1}, {4, 1}};
        int expected = 2;

        int actual = solution.maxBuilding(num, restrictions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, restrictions = []
        // Output: 5
        int num = 6;
        int[][] restrictions = new int[][]{};
        int expected = 5;

        int actual = solution.maxBuilding(num, restrictions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 10, restrictions = [[5,3],[2,5],[7,4],[10,3]]
        // Output: 5
        int num = 10;
        int[][] restrictions = new int[][]{{5, 3}, {2, 5}, {7, 4}, {10, 3}};
        int expected = 5;

        int actual = solution.maxBuilding(num, restrictions);

        assertEquals(expected, actual);
    }
}
