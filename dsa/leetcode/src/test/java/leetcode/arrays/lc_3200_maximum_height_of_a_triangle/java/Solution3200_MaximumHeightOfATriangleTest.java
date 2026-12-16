package leetcode.arrays.lc_3200_maximum_height_of_a_triangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3200_MaximumHeightOfATriangle}.
 * Problem: Maximum Height of a Triangle - https://leetcode.com/problems/maximum-height-of-a-triangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3200_MaximumHeightOfATriangleTest {

    private final Solution3200_MaximumHeightOfATriangle solution = new Solution3200_MaximumHeightOfATriangle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  red = 2, blue = 4
        // Output: 3
        int red = 2;
        int blue = 4;
        int expected = 3;

        int actual = solution.maxHeightOfTriangle(red, blue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  red = 2, blue = 1
        // Output: 2
        int red = 2;
        int blue = 1;
        int expected = 2;

        int actual = solution.maxHeightOfTriangle(red, blue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  red = 1, blue = 1
        // Output: 1
        int red = 1;
        int blue = 1;
        int expected = 1;

        int actual = solution.maxHeightOfTriangle(red, blue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  red = 10, blue = 1
        // Output: 2
        int red = 10;
        int blue = 1;
        int expected = 2;

        int actual = solution.maxHeightOfTriangle(red, blue);

        assertEquals(expected, actual);
    }
}
