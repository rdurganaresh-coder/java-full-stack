package leetcode.trees.lc_3382_maximum_area_rectangle_with_point_constraints_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2}.
 * Problem: Maximum Area Rectangle With Point Constraints II - https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2Test {

    private final Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2 solution = new Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  xCoord = [1,1,3,3], yCoord = [1,3,1,3]
        // Output: 4
        int[] xCoord = new int[]{1, 1, 3, 3};
        int[] yCoord = new int[]{1, 3, 1, 3};
        long expected = 4L;

        long actual = solution.maxRectangleArea(xCoord, yCoord);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  xCoord = [1,1,3,3,2], yCoord = [1,3,1,3,2]
        // Output: -1
        int[] xCoord = new int[]{1, 1, 3, 3, 2};
        int[] yCoord = new int[]{1, 3, 1, 3, 2};
        long expected = -1L;

        long actual = solution.maxRectangleArea(xCoord, yCoord);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  xCoord = [1,1,3,3,1,3], yCoord = [1,3,1,3,2,2]
        // Output: 2
        int[] xCoord = new int[]{1, 1, 3, 3, 1, 3};
        int[] yCoord = new int[]{1, 3, 1, 3, 2, 2};
        long expected = 2L;

        long actual = solution.maxRectangleArea(xCoord, yCoord);

        assertEquals(expected, actual);
    }
}
