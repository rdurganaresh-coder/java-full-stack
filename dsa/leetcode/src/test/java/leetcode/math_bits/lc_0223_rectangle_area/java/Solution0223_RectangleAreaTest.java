package leetcode.math_bits.lc_0223_rectangle_area.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0223_RectangleArea}.
 * Problem: Rectangle Area - https://leetcode.com/problems/rectangle-area/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0223_RectangleAreaTest {

    private final Solution0223_RectangleArea solution = new Solution0223_RectangleArea();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ax1 = -3, ay1 = 0, ax2 = 3, ay2 = 4, bx1 = 0, by1 = -1, bx2 = 9, by2 = 2
        // Output: 45
        int ax1 = -3;
        int ay1 = 0;
        int ax2 = 3;
        int ay2 = 4;
        int bx1 = 0;
        int by1 = -1;
        int bx2 = 9;
        int by2 = 2;
        int expected = 45;

        int actual = solution.computeArea(ax1, ay1, ax2, ay2, bx1, by1, bx2, by2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ax1 = -2, ay1 = -2, ax2 = 2, ay2 = 2, bx1 = -2, by1 = -2, bx2 = 2, by2 = 2
        // Output: 16
        int ax1 = -2;
        int ay1 = -2;
        int ax2 = 2;
        int ay2 = 2;
        int bx1 = -2;
        int by1 = -2;
        int bx2 = 2;
        int by2 = 2;
        int expected = 16;

        int actual = solution.computeArea(ax1, ay1, ax2, ay2, bx1, by1, bx2, by2);

        assertEquals(expected, actual);
    }
}
