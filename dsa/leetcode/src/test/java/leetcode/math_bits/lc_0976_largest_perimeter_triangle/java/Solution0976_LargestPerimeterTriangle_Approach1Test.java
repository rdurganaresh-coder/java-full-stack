package leetcode.math_bits.lc_0976_largest_perimeter_triangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0976_LargestPerimeterTriangle_Approach1}.
 * Problem: Largest Perimeter Triangle - https://leetcode.com/problems/largest-perimeter-triangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0976_LargestPerimeterTriangle_Approach1Test {

    private final Solution0976_LargestPerimeterTriangle_Approach1 solution = new Solution0976_LargestPerimeterTriangle_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,2]
        // Output: 5
        int[] A = new int[]{2, 1, 2};
        int expected = 5;

        int actual = solution.largestPerimeter(A);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,1,10]
        // Output: 0
        int[] A = new int[]{1, 2, 1, 10};
        int expected = 0;

        int actual = solution.largestPerimeter(A);

        assertEquals(expected, actual);
    }
}
