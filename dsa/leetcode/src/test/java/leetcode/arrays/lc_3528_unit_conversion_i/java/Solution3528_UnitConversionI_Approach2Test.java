package leetcode.arrays.lc_3528_unit_conversion_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3528_UnitConversionI_Approach2}.
 * Problem: Unit Conversion I - https://leetcode.com/problems/unit-conversion-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3528_UnitConversionI_Approach2Test {

    private final Solution3528_UnitConversionI_Approach2 solution = new Solution3528_UnitConversionI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  conversions = [[0,1,2],[1,2,3]]
        // Output: [1,2,6]
        int[][] conversions = new int[][]{{0, 1, 2}, {1, 2, 3}};
        int[] expected = new int[]{1, 2, 6};

        int[] actual = solution.baseUnitConversions(conversions);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  conversions = [[0,1,2],[0,2,3],[1,3,4],[1,4,5],[2,5,2],[4,6,3],[5,7,4]]
        // Output: [1,2,3,8,10,6,30,24]
        int[][] conversions = new int[][]{{0, 1, 2}, {0, 2, 3}, {1, 3, 4}, {1, 4, 5}, {2, 5, 2}, {4, 6, 3}, {5, 7, 4}};
        int[] expected = new int[]{1, 2, 3, 8, 10, 6, 30, 24};

        int[] actual = solution.baseUnitConversions(conversions);

        assertArrayEquals(expected, actual);
    }
}
