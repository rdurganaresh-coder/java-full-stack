package leetcode.arrays.lc_2971_find_polygon_with_the_largest_perimeter.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2971_FindPolygonWithTheLargestPerimeter_Approach1}.
 * Problem: Find Polygon With the Largest Perimeter - https://leetcode.com/problems/find-polygon-with-the-largest-perimeter/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2971_FindPolygonWithTheLargestPerimeter_Approach1Test {

    private final Solution2971_FindPolygonWithTheLargestPerimeter_Approach1 solution = new Solution2971_FindPolygonWithTheLargestPerimeter_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,5,5]
        // Output: 15
        int[] nums = new int[]{5, 5, 5};
        long expected = 15L;

        long actual = solution.largestPerimeter(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,12,1,2,5,50,3]
        // Output: 12
        int[] nums = new int[]{1, 12, 1, 2, 5, 50, 3};
        long expected = 12L;

        long actual = solution.largestPerimeter(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,5,50]
        // Output: -1
        int[] nums = new int[]{5, 5, 50};
        long expected = -1L;

        long actual = solution.largestPerimeter(nums);

        assertEquals(expected, actual);
    }
}
