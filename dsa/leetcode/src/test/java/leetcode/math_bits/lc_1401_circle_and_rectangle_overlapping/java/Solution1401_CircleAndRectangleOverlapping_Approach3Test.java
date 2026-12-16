package leetcode.math_bits.lc_1401_circle_and_rectangle_overlapping.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1401_CircleAndRectangleOverlapping_Approach3}.
 * Problem: Circle and Rectangle Overlapping - https://leetcode.com/problems/circle-and-rectangle-overlapping/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1401_CircleAndRectangleOverlapping_Approach3Test {

    private final Solution1401_CircleAndRectangleOverlapping_Approach3 solution = new Solution1401_CircleAndRectangleOverlapping_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  radius = 1, xCenter = 0, yCenter = 0, x1 = 1, y1 = -1, x2 = 3, y2 = 1
        // Output: true
        int radius = 1;
        int xCenter = 0;
        int yCenter = 0;
        int x1 = 1;
        int y1 = -1;
        int x2 = 3;
        int y2 = 1;
        boolean expected = true;

        boolean actual = solution.checkOverlap(radius, xCenter, yCenter, x1, y1, x2, y2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  radius = 1, xCenter = 1, yCenter = 1, x1 = 1, y1 = -3, x2 = 2, y2 = -1
        // Output: false
        int radius = 1;
        int xCenter = 1;
        int yCenter = 1;
        int x1 = 1;
        int y1 = -3;
        int x2 = 2;
        int y2 = -1;
        boolean expected = false;

        boolean actual = solution.checkOverlap(radius, xCenter, yCenter, x1, y1, x2, y2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  radius = 1, xCenter = 0, yCenter = 0, x1 = -1, y1 = 0, x2 = 0, y2 = 1
        // Output: true
        int radius = 1;
        int xCenter = 0;
        int yCenter = 0;
        int x1 = -1;
        int y1 = 0;
        int x2 = 0;
        int y2 = 1;
        boolean expected = true;

        boolean actual = solution.checkOverlap(radius, xCenter, yCenter, x1, y1, x2, y2);

        assertEquals(expected, actual);
    }
}
